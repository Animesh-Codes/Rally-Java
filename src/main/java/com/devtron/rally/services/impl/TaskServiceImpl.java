package com.devtron.rally.services.impl;

import com.devtron.rally.domain.entities.Task;
import com.devtron.rally.domain.entities.TaskList;
import com.devtron.rally.domain.entities.TaskPriority;
import com.devtron.rally.domain.entities.TaskStatus;
import com.devtron.rally.repository.TaskListRepository;
import com.devtron.rally.repository.TaskRepository;
import com.devtron.rally.services.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class TaskServiceImpl implements TaskService {

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private TaskListRepository taskListRepository;

    @Override
    public List<Task> getAllTasks(UUID taskListId) {
        return taskRepository.findByTaskListId(taskListId);
    }

    @Override
    public Task createTask(UUID taskListId, Task task) {
        if (null != task.getId()) {
            throw new IllegalArgumentException("New Task cannot have an ID");
        }
        if (null == task.getName() || task.getName().isEmpty()) {
            throw new IllegalArgumentException("Task name cannot be null or empty");
        }

        TaskPriority taskPriority = Optional.ofNullable(task.getPriority()).orElse(TaskPriority.MEDIUM);
        TaskStatus taskStatus = task.getStatus() != null ? task.getStatus() : TaskStatus.OPEN;
        TaskList taskList = Optional.of(taskListRepository.findById(taskListId))
                .orElseThrow(() -> new IllegalArgumentException("TaskList with ID " + taskListId + " does not exist"))
                .get();

        Task taskToSave = new Task();
        taskToSave.setName(task.getName());
        taskToSave.setDescription(task.getDescription());
        taskToSave.setPriority(taskPriority);
        taskToSave.setStatus(taskStatus);
        taskToSave.setDateCreated(task.getDateCreated());
        taskToSave.setTaskList(taskList);
        return taskRepository.save(taskToSave);
    }

    @Override
    public Task getTaskById(UUID taskListId, UUID taskId) {
        return taskRepository.findByIdAndTaskListId(taskId, taskListId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Task with ID " + taskId + " does not exist in TaskList with ID " + taskListId));
    }

    @Override
    public Task updateTask(UUID taskListId, UUID taskId, Task task) {
        if (null == taskId) {
            throw new IllegalArgumentException("Task ID cannot be null");
        }
        if (!taskId.equals(task.getId())) {
            throw new IllegalArgumentException("Task ID mismatch");
        }

        Task existingTask = taskRepository.findByIdAndTaskListId(taskId, taskListId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Task with ID " + taskId + " does not exist in TaskList with ID " + taskListId));

        existingTask.setName(task.getName());
        existingTask.setDescription(task.getDescription());
        existingTask.setPriority(task.getPriority() != null ? task.getPriority() : existingTask.getPriority());
        existingTask.setStatus(task.getStatus() != null ? task.getStatus() : existingTask.getStatus());
        existingTask
                .setDateUpdated(task.getDateCreated() != null ? task.getDateCreated() : existingTask.getDateCreated());
        existingTask.setDateCreated(
                task.getDateCreated() != null ? task.getDateCreated() : existingTask.getDateCreated());
        return taskRepository.save(existingTask);
    }

    @Override
    public void deleteTask(UUID taskListId, UUID taskId) {
        Task existingTask = taskRepository.findByIdAndTaskListId(taskId, taskListId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Task with ID " + taskId + " does not exist in TaskList with ID " + taskListId));
        taskRepository.delete(existingTask);

    }
}
