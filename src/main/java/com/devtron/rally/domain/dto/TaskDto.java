package com.devtron.rally.domain.dto;

import com.devtron.rally.domain.entities.TaskPriority;
import com.devtron.rally.domain.entities.TaskStatus;

import java.time.LocalDateTime;
import java.util.UUID;

public record TaskDto(
        UUID id,
        String title,
        String description,
        LocalDateTime dueDate,
        TaskPriority priority,
        TaskStatus status
) {
}
