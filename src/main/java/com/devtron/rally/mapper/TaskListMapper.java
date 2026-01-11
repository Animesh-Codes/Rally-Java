package com.devtron.rally.mapper;

import com.devtron.rally.domain.dto.TaskListDto;
import com.devtron.rally.domain.entities.TaskList;

public interface TaskListMapper {

    public TaskListDto fromTaskListToDto(TaskList taskList);
    public TaskList fromDtoToTaskList(TaskListDto taskListDto);
}
