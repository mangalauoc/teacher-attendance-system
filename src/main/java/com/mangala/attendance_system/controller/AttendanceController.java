package com.mangala.attendance_system.controller;

import com.mangala.attendance_system.dto.request.AttendanceMarkRequest;
import com.mangala.attendance_system.dto.response.AttendanceResponse;
import com.mangala.attendance_system.security.UserPrincipal;
import com.mangala.attendance_system.service.AttendanceService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/attendance")
@RequiredArgsConstructor
public class AttendanceController {

    private final AttendanceService attendanceService;

    @PostMapping("/mark")
    public ResponseEntity<AttendanceResponse> markOwnAttendance(
            @Valid @RequestBody AttendanceMarkRequest request,
            @AuthenticationPrincipal UserPrincipal userPrincipal) {

        AttendanceResponse response = attendanceService.markOwnAttendance(userPrincipal.getId(), request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/mark/{teacherId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'PRINCIPAL')")
    public ResponseEntity<AttendanceResponse> markAttendanceForTeacher(
            @PathVariable Long teacherId,
            @Valid @RequestBody AttendanceMarkRequest request,
            @AuthenticationPrincipal UserPrincipal userPrincipal) {

        AttendanceResponse response = attendanceService.markAttendanceForTeacher(
            userPrincipal.getId(), teacherId, request
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping("/my")
    public ResponseEntity<List<AttendanceResponse>> getMyAttendance(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
            @AuthenticationPrincipal UserPrincipal userPrincipal) {

        List<AttendanceResponse> response = attendanceService.getAttendanceForUser(
            userPrincipal.getId(), userPrincipal.getId(), startDate, endDate
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping("/teacher/{teacherId}")
    public ResponseEntity<List<AttendanceResponse>> getTeacherAttendance(
            @PathVariable Long teacherId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
            @AuthenticationPrincipal UserPrincipal userPrincipal) {

        List<AttendanceResponse> response = attendanceService.getAttendanceForUser(
            userPrincipal.getId(), teacherId, startDate, endDate
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping("/summary")
    public ResponseEntity<List<AttendanceResponse>> getAttendanceSummary(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
            @AuthenticationPrincipal UserPrincipal userPrincipal) {

        List<AttendanceResponse> response = attendanceService.getAttendanceSummary(
            userPrincipal.getId(), startDate, endDate
        );
        return ResponseEntity.ok(response);
    }
}
