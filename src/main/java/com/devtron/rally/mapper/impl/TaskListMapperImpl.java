package com.devtron.rally.mapper.impl;

import com.devtron.rally.domain.dto.TaskListDto;
import com.devtron.rally.domain.entities.TaskList;
import com.devtron.rally.mapper.TaskListMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class TaskListMapperImpl implements TaskListMapper {

    @Autowired
    private TaskMapperImpl taskMapper;

    private double calculateProgressPercentage(TaskList taskList) {
        if (taskList.getTasks() == null || taskList.getTasks().isEmpty()) {
            return 0.0;
        }
        long completedTasks = taskList.getTasks().stream()
                .filter(task -> task.getStatus() != null && task.getStatus().name().equals("COMPLETED"))
                .count();
        return (completedTasks * 100.0) / taskList.getTasks().size();
    }

    @Override
    public TaskList fromDtoToTaskList(TaskListDto taskListDto) {
        if (taskListDto == null) {
            return null;
        }
        TaskList taskList = new TaskList();
        taskList.setId(taskListDto.id());
        taskList.setTitle(taskListDto.title());
        taskList.setDescription(taskListDto.description());
        taskList.setTasks(Optional.ofNullable(taskListDto.tasks()).orElseThrow().stream()
                .map(taskDto -> {
                    // Assuming you have a TaskMapper to convert TaskDto to Task
                    return taskMapper.fromDTO(taskDto);
                })
                .toList());
        ;
        taskList.setDateCreated(null);
        taskList.setDateUpdated(null);
        // Note: tasks, countOfTasks, and progressPercentage are not set here
        return taskList;
    }

    @Override
    public TaskListDto fromTaskListToDto(TaskList taskList) {
        if (taskList == null) {
            return null;
        }
        return new TaskListDto(
                taskList.getId(),
                taskList.getTitle(),
                taskList.getDescription(),
                taskList.getTasks() != null ? taskList.getTasks().size() : 0,
                calculateProgressPercentage(taskList),
                Optional.ofNullable(taskList.getTasks()).orElseThrow().stream()
                        .map(task -> {
                            // Assuming you have a TaskMapper to convert Task to TaskDto
                            return taskMapper.toDTO(task);
                        })
                        .toList()
        );


    }
}
