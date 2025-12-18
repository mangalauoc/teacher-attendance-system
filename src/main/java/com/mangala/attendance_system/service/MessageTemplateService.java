package com.mangala.attendance_system.service;

import com.mangala.attendance_system.entity.MessageTemplate;
import com.mangala.attendance_system.entity.User;
import com.mangala.attendance_system.exception.ResourceNotFoundException;
import com.mangala.attendance_system.repository.MessageTemplateRepository;
import com.mangala.attendance_system.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class MessageTemplateService {

    private final MessageTemplateRepository messageTemplateRepository;
    private final UserRepository userRepository;

    public String getMessageForAbsentTeacher(Long teacherId, LocalDate date) {
        User teacher = userRepository.findById(teacherId)
            .orElseThrow(() -> new ResourceNotFoundException("Teacher", "id", teacherId));

        Long schoolId = teacher.getSchool() != null ? teacher.getSchool().getId() : null;

        MessageTemplate template = messageTemplateRepository
            .findTemplateByKeyAndSchool("ABSENT_NOTIFICATION", schoolId)
            .orElseThrow(() -> new ResourceNotFoundException("Message template not found for ABSENT_NOTIFICATION"));

        String message = template.getMessageContent();
        message = message.replace("{teacherName}", teacher.getFullName());
        message = message.replace("{date}", date.toString());

        return message;
    }
}
