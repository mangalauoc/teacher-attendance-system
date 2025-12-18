package com.mangala.attendance_system.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class MessageTemplateRequest {

    @NotBlank(message = "Template name is required")
    private String templateName;

    @NotBlank(message = "Template key is required")
    private String templateKey;

    @NotBlank(message = "Message content is required")
    private String messageContent;

    private Long schoolId; // NULL for system-wide

    private Boolean isActive = true;
}
