package com.mangala.attendance_system.service;

import com.mangala.attendance_system.dto.request.AttendanceMarkRequest;
import com.mangala.attendance_system.dto.response.AttendanceResponse;
import com.mangala.attendance_system.entity.AttendanceRecord;
import com.mangala.attendance_system.entity.User;
import com.mangala.attendance_system.entity.enums.AttendanceStatus;
import com.mangala.attendance_system.entity.enums.MarkingType;
import com.mangala.attendance_system.entity.enums.Role;
import com.mangala.attendance_system.exception.BadRequestException;
import com.mangala.attendance_system.exception.ResourceNotFoundException;
import com.mangala.attendance_system.exception.UnauthorizedException;
import com.mangala.attendance_system.repository.AttendanceRecordRepository;
import com.mangala.attendance_system.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AttendanceService {

    private final AttendanceRecordRepository attendanceRecordRepository;
    private final UserRepository userRepository;
    private final NotificationService notificationService;

    @Transactional
    public AttendanceResponse markOwnAttendance(Long userId, AttendanceMarkRequest request) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new ResourceNotFoundException("User", "id", userId));

        // Check if already marked for this date
        Optional<AttendanceRecord> existing = attendanceRecordRepository
            .findByUserIdAndAttendanceDate(userId, request.getAttendanceDate());

        if (existing.isPresent()) {
            throw new BadRequestException("Attendance already marked for this date");
        }

        // Validate date is not in future
        if (request.getAttendanceDate().isAfter(LocalDate.now())) {
            throw new BadRequestException("Cannot mark attendance for future dates");
        }

        AttendanceRecord record = AttendanceRecord.builder()
            .user(user)
            .attendanceDate(request.getAttendanceDate())
            .status(request.getStatus())
            .checkInTime(request.getCheckInTime())
            .checkOutTime(request.getCheckOutTime())
            .markedBy(user)
            .markingType(MarkingType.SELF)
            .notes(request.getNotes())
            .build();

        attendanceRecordRepository.save(record);

        // Send notification if absent
        if (record.getStatus() == AttendanceStatus.ABSENT) {
            notificationService.sendAbsentNotification(record);
        }

        return mapToResponse(record);
    }

    @Transactional
    public AttendanceResponse markAttendanceForTeacher(Long adminId, Long teacherId, AttendanceMarkRequest request) {
        User admin = userRepository.findById(adminId)
            .orElseThrow(() -> new ResourceNotFoundException("User", "id", adminId));

        User teacher = userRepository.findById(teacherId)
            .orElseThrow(() -> new ResourceNotFoundException("Teacher", "id", teacherId));

        // Authorization check: Principal can only mark for teachers in their school
        if (admin.getRole() == Role.PRINCIPAL) {
            if (admin.getSchool() == null || teacher.getSchool() == null ||
                !admin.getSchool().getId().equals(teacher.getSchool().getId())) {
                throw new UnauthorizedException("Cannot mark attendance for teacher in different school");
            }
        }

        // Check if already marked
        Optional<AttendanceRecord> existing = attendanceRecordRepository
            .findByUserIdAndAttendanceDate(teacherId, request.getAttendanceDate());

        AttendanceRecord record;
        if (existing.isPresent()) {
            // Update existing record
            record = existing.get();
            record.setStatus(request.getStatus());
            record.setCheckInTime(request.getCheckInTime());
            record.setCheckOutTime(request.getCheckOutTime());
            record.setMarkedBy(admin);
            record.setMarkingType(MarkingType.ADMIN);
            record.setNotes(request.getNotes());
        } else {
            // Create new record
            record = AttendanceRecord.builder()
                .user(teacher)
                .attendanceDate(request.getAttendanceDate())
                .status(request.getStatus())
                .checkInTime(request.getCheckInTime())
                .checkOutTime(request.getCheckOutTime())
                .markedBy(admin)
                .markingType(MarkingType.ADMIN)
                .notes(request.getNotes())
                .build();
        }

        attendanceRecordRepository.save(record);

        // Send notification if absent
        if (record.getStatus() == AttendanceStatus.ABSENT) {
            notificationService.sendAbsentNotification(record);
        }

        return mapToResponse(record);
    }

    public List<AttendanceResponse> getAttendanceForUser(Long requesterId, Long targetUserId,
                                                          LocalDate startDate, LocalDate endDate) {
        User requester = userRepository.findById(requesterId)
            .orElseThrow(() -> new ResourceNotFoundException("User", "id", requesterId));

        User target = userRepository.findById(targetUserId)
            .orElseThrow(() -> new ResourceNotFoundException("User", "id", targetUserId));

        if (!canViewAttendance(requester, target)) {
            throw new UnauthorizedException("You do not have permission to view this user's attendance");
        }

        List<AttendanceRecord> records = attendanceRecordRepository
            .findByUserIdAndAttendanceDateBetween(targetUserId, startDate, endDate);

        return records.stream()
            .map(this::mapToResponse)
            .collect(Collectors.toList());
    }

    public List<AttendanceResponse> getAttendanceSummary(Long requesterId, LocalDate startDate, LocalDate endDate) {
        User requester = userRepository.findById(requesterId)
            .orElseThrow(() -> new ResourceNotFoundException("User", "id", requesterId));

        List<AttendanceRecord> records;

        switch (requester.getRole()) {
            case ADMIN:
                // Admin can see all
                records = attendanceRecordRepository.findAll().stream()
                    .filter(r -> !r.getAttendanceDate().isBefore(startDate) &&
                                 !r.getAttendanceDate().isAfter(endDate))
                    .collect(Collectors.toList());
                break;

            case PRINCIPAL:
                // Principal sees all in their school
                records = attendanceRecordRepository.findBySchoolAndDateRange(
                    requester.getSchool().getId(), startDate, endDate);
                break;

            case TEACHER_IN_CHARGE:
                // TIC sees assigned teachers
                records = attendanceRecordRepository.findByTeacherInChargeAndDateRange(
                    requesterId, startDate, endDate);
                break;

            case TEACHER:
                // Teacher sees only own
                records = attendanceRecordRepository.findByUserIdAndAttendanceDateBetween(
                    requesterId, startDate, endDate);
                break;

            default:
                throw new UnauthorizedException("Invalid role");
        }

        return records.stream()
            .map(this::mapToResponse)
            .collect(Collectors.toList());
    }

    private boolean canViewAttendance(User requester, User target) {
        // Admin can view all
        if (requester.getRole() == Role.ADMIN) {
            return true;
        }

        // Principal can view all in their school
        if (requester.getRole() == Role.PRINCIPAL) {
            return requester.getSchool() != null && target.getSchool() != null &&
                   requester.getSchool().getId().equals(target.getSchool().getId());
        }

        // Teacher-in-Charge can view assigned teachers
        if (requester.getRole() == Role.TEACHER_IN_CHARGE) {
            return target.getTeacherInCharge() != null &&
                   target.getTeacherInCharge().getId().equals(requester.getId());
        }

        // Teacher can only view own
        return requester.getId().equals(target.getId());
    }

    private AttendanceResponse mapToResponse(AttendanceRecord record) {
        return AttendanceResponse.builder()
            .id(record.getId())
            .userId(record.getUser().getId())
            .userName(record.getUser().getFullName())
            .attendanceDate(record.getAttendanceDate())
            .status(record.getStatus())
            .checkInTime(record.getCheckInTime())
            .checkOutTime(record.getCheckOutTime())
            .markedBy(record.getMarkedBy().getId())
            .markedByName(record.getMarkedBy().getFullName())
            .markingType(record.getMarkingType())
            .notes(record.getNotes())
            .build();
    }
}
