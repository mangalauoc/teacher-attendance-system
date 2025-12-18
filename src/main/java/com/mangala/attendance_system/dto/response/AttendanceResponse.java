package com.mangala.attendance_system.dto.response;

import com.mangala.attendance_system.entity.enums.AttendanceStatus;
import com.mangala.attendance_system.entity.enums.MarkingType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AttendanceResponse {

    private Long id;
    private Long userId;
    private String userName;
    private LocalDate attendanceDate;
    private AttendanceStatus status;
    private LocalTime checkInTime;
    private LocalTime checkOutTime;
    private Long markedBy;
    private String markedByName;
    private MarkingType markingType;
    private String notes;
}
