package com.mangala.attendance_system.service;

import com.mangala.attendance_system.dto.response.NotificationResponse;
import com.mangala.attendance_system.entity.AttendanceRecord;
import com.mangala.attendance_system.entity.Notification;
import com.mangala.attendance_system.entity.User;
import com.mangala.attendance_system.entity.enums.NotificationType;
import com.mangala.attendance_system.exception.ResourceNotFoundException;
import com.mangala.attendance_system.exception.UnauthorizedException;
import com.mangala.attendance_system.repository.NotificationRepository;
import com.mangala.attendance_system.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationRepository notificationRepository;
    private final UserRepository userRepository;
    private final MessageTemplateService messageTemplateService;

    @Transactional
    public void createNotification(Long userId, String title, String message, NotificationType type) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new ResourceNotFoundException("User", "id", userId));

        Notification notification = Notification.builder()
            .user(user)
            .title(title)
            .message(message)
            .notificationType(type)
            .isRead(false)
            .build();

        notificationRepository.save(notification);
    }

    @Transactional
    public void sendAbsentNotification(AttendanceRecord record) {
        String message = messageTemplateService.getMessageForAbsentTeacher(
            record.getUser().getId(),
            record.getAttendanceDate()
        );

        Notification notification = Notification.builder()
            .user(record.getUser())
            .title("Attendance Alert")
            .message(message)
            .notificationType(NotificationType.ATTENDANCE_ABSENT)
            .isRead(false)
            .relatedEntityType("ATTENDANCE")
            .relatedEntityId(record.getId())
            .build();

        notificationRepository.save(notification);
    }

    public List<NotificationResponse> getUserNotifications(Long userId) {
        return notificationRepository.findByUserIdOrderByCreatedAtDesc(userId)
            .stream()
            .map(this::mapToResponse)
            .collect(Collectors.toList());
    }

    public List<NotificationResponse> getUnreadNotifications(Long userId) {
        return notificationRepository.findByUserIdAndIsReadOrderByCreatedAtDesc(userId, false)
            .stream()
            .map(this::mapToResponse)
            .collect(Collectors.toList());
    }

    public Long getUnreadCount(Long userId) {
        return notificationRepository.countUnreadByUserId(userId);
    }

    @Transactional
    public void markAsRead(Long notificationId, Long userId) {
        Notification notification = notificationRepository.findById(notificationId)
            .orElseThrow(() -> new ResourceNotFoundException("Notification", "id", notificationId));

        if (!notification.getUser().getId().equals(userId)) {
            throw new UnauthorizedException("You cannot mark this notification as read");
        }

        notification.setIsRead(true);
        notification.setReadAt(LocalDateTime.now());
        notificationRepository.save(notification);
    }

    @Transactional
    public void deleteNotification(Long notificationId, Long userId) {
        Notification notification = notificationRepository.findById(notificationId)
            .orElseThrow(() -> new ResourceNotFoundException("Notification", "id", notificationId));

        if (!notification.getUser().getId().equals(userId)) {
            throw new UnauthorizedException("You cannot delete this notification");
        }

        notificationRepository.delete(notification);
    }

    private NotificationResponse mapToResponse(Notification notification) {
        return NotificationResponse.builder()
            .id(notification.getId())
            .title(notification.getTitle())
            .message(notification.getMessage())
            .notificationType(notification.getNotificationType())
            .isRead(notification.getIsRead())
            .relatedEntityType(notification.getRelatedEntityType())
            .relatedEntityId(notification.getRelatedEntityId())
            .createdAt(notification.getCreatedAt())
            .readAt(notification.getReadAt())
            .build();
    }
}
