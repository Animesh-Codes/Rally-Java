package com.devtron.rally.domain.dto;

import java.util.List;
import java.util.UUID;

public record TaskListDto(
        UUID id,
        String title,
        String description,
        Integer countOfTasks,
        Double progressPercentage,
        List<TaskDto> tasks
) {
}
