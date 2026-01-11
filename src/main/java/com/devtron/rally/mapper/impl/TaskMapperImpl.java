package com.devtron.rally.mapper.impl;

import com.devtron.rally.domain.dto.TaskDto;
import com.devtron.rally.domain.entities.Task;
import com.devtron.rally.mapper.TaskMapper;
import org.springframework.stereotype.Component;

@Component
public class TaskMapperImpl implements TaskMapper {

    @Override
    public Task fromDTO(TaskDto taskDto) {
        if (taskDto == null) {
            return null;
        }
        Task task = new Task();
        task.setId(taskDto.id());
        task.setName(taskDto.title());
        task.setDescription(taskDto.description());
        task.setDateCreated(taskDto.dueDate());
        task.setPriority(taskDto.priority());
        task.setStatus(taskDto.status());
        task.setDateUpdated(null); // Assuming dateUpdated is set elsewhere
        return task;
    }

    @Override
    public TaskDto toDTO(Task task) {
        if (task == null) {
            return null;
        }
        return new TaskDto(
                task.getId(),
                task.getName(),
                task.getDescription(),
                task.getDateCreated(),
                task.getPriority(),
                task.getStatus()
        );

    }
}
