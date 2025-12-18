package com.mangala.attendance_system.dto.request;

import com.mangala.attendance_system.entity.enums.AttendanceStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class AttendanceMarkRequest {

    @NotNull(message = "Attendance date is required")
    private LocalDate attendanceDate;

    @NotNull(message = "Status is required")
    private AttendanceStatus status;

    private LocalTime checkInTime;

    private LocalTime checkOutTime;

    private String notes;
}
