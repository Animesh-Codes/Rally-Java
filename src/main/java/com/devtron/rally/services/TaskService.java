package com.devtron.rally.services;

import com.devtron.rally.domain.entities.Task;

import java.util.List;
import java.util.UUID;

public interface TaskService {

    public List<Task> getAllTasks(UUID taskListId);

    public Task createTask(UUID taskListId, Task task);

    public Task getTaskById(UUID taskListId, UUID taskId);

    public Task updateTask(UUID taskListId, UUID taskId, Task task);

    public void deleteTask(UUID taskListId, UUID taskId);

}
