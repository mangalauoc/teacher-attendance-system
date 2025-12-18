package com.mangala.attendance_system.repository;

import com.mangala.attendance_system.entity.AttendanceRecord;
import com.mangala.attendance_system.entity.enums.AttendanceStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface AttendanceRecordRepository extends JpaRepository<AttendanceRecord, Long> {

    // Find by user and date range
    List<AttendanceRecord> findByUserIdAndAttendanceDateBetween(Long userId, LocalDate startDate, LocalDate endDate);

    // Find by user and specific date
    Optional<AttendanceRecord> findByUserIdAndAttendanceDate(Long userId, LocalDate date);

    // For Teacher-in-Charge: Find all attendance for assigned teachers
    @Query("SELECT a FROM AttendanceRecord a WHERE a.user.teacherInCharge.id = :ticId " +
           "AND a.attendanceDate BETWEEN :startDate AND :endDate")
    List<AttendanceRecord> findByTeacherInChargeAndDateRange(
        @Param("ticId") Long ticId,
        @Param("startDate") LocalDate startDate,
        @Param("endDate") LocalDate endDate);

    // For Principal: Find all attendance in school
    @Query("SELECT a FROM AttendanceRecord a WHERE a.user.school.id = :schoolId " +
           "AND a.attendanceDate BETWEEN :startDate AND :endDate")
    List<AttendanceRecord> findBySchoolAndDateRange(
        @Param("schoolId") Long schoolId,
        @Param("startDate") LocalDate startDate,
        @Param("endDate") LocalDate endDate);

    // Find absent teachers for notification
    @Query("SELECT a FROM AttendanceRecord a WHERE a.status = :status " +
           "AND a.attendanceDate = :date")
    List<AttendanceRecord> findByStatusAndDate(
        @Param("status") AttendanceStatus status,
        @Param("date") LocalDate date);

    // Find all attendance for a specific date
    List<AttendanceRecord> findByAttendanceDate(LocalDate date);
}
