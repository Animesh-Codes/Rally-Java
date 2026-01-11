package com.devtron.rally.mapper;

import com.devtron.rally.domain.dto.TaskDto;
import com.devtron.rally.domain.entities.Task;

public interface TaskMapper {

    public Task fromDTO(TaskDto taskDto);

    public TaskDto toDTO(Task task);
}
