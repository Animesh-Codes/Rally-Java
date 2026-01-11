package com.devtron.rally.services;

import com.devtron.rally.domain.entities.TaskList;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public interface TaskListService {

    public List<TaskList> getAllTaskLists();

    public TaskList createTaskList(TaskList taskList);

    public Optional<TaskList> getTaskListById(UUID taskListId);

    public TaskList updateTaskList(UUID Id ,TaskList taskList);

    public void deleteTaskList(UUID taskListId);
}
