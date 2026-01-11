package com.devtron.rally.services.impl;

import com.devtron.rally.domain.entities.TaskList;
import com.devtron.rally.repository.TaskListRepository;
import com.devtron.rally.services.TaskListService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

@Service
public class TaskListServiceImpl implements TaskListService {

    @Autowired
    private TaskListRepository taskListRepository;

    @Override
    public List<TaskList> getAllTaskLists() {
        // Implementation goes here
        return taskListRepository.findAll();
    }

    @Override
    public TaskList createTaskList(TaskList taskList) {
        if (taskList == null) {
            throw new IllegalArgumentException("TaskList cannot be null");
        }
        if(taskList.getTitle() == null || taskList.getTitle().isEmpty()) {
            throw new IllegalArgumentException("TaskList title cannot be null or empty");
        }
        if(null != taskList.getId()) {
            throw new IllegalArgumentException("New TaskList cannot have an ID");
        }
        LocalDateTime now = LocalDateTime.now();
        return taskListRepository.save(new TaskList(null, taskList.getTitle(), taskList.getDescription(), taskList.getTasks(), now, now));
    }

    @Override
    public Optional<TaskList> getTaskListById(UUID taskListId) {
        return taskListRepository.findById(taskListId);
    }

    @Override
    public TaskList updateTaskList(UUID Id, TaskList taskList) {
        if (Id == null) {
            throw new IllegalArgumentException("TaskList ID cannot be null");
        }
        if (!Objects.equals(Id, taskList.getId())) {
            throw new IllegalArgumentException("TaskList ID mismatch");
        }
        Optional<TaskList> existingTaskListOpt = taskListRepository.findById(Id);
        if (existingTaskListOpt.isEmpty()) {
            throw new IllegalArgumentException("TaskList with ID " + Id + " does not exist");
        }
        TaskList existingTaskList = existingTaskListOpt.get();
        existingTaskList.setTitle(taskList.getTitle());
        existingTaskList.setDescription(taskList.getDescription());
        existingTaskList.setTasks(taskList.getTasks());
        existingTaskList.setDateUpdated(LocalDateTime.now());
        return taskListRepository.save(existingTaskList);
    }

    @Override
    public void deleteTaskList(UUID taskListId) {
        if (taskListId == null) {
            throw new IllegalArgumentException("TaskList ID cannot be null");
        }
        taskListRepository.deleteById(taskListId);
    }
}
