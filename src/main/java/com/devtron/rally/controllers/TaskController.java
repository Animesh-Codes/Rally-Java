package com.devtron.rally.controllers;

import com.devtron.rally.domain.dto.TaskDto;
import com.devtron.rally.mapper.TaskListMapper;
import com.devtron.rally.mapper.TaskMapper;
import com.devtron.rally.services.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/task-lists/{task_list_id}/tasks")
public class TaskController {

    @Autowired
    private TaskService taskService;

    @Autowired
    private TaskMapper taskMapper;

    @GetMapping
    public List<TaskDto> getAllTasks(@PathVariable("task_list_id") String taskListId) {
        return taskService.getAllTasks(java.util.UUID.fromString(taskListId)).stream()
                .map(task -> taskMapper.toDTO(task))
                .toList();
    }

    @PostMapping
    public TaskDto createTask(@PathVariable("task_list_id") String taskListId, @RequestBody TaskDto taskDto) {
        return taskMapper.toDTO(taskService.createTask(
                java.util.UUID.fromString(taskListId),
                taskMapper.fromDTO(taskDto)
        ));
    }

    @GetMapping("/{task_id}")
    public TaskDto getTaskById(@PathVariable("task_list_id") String taskListId,
                               @PathVariable("task_id") String taskId) {
        return taskMapper.toDTO(taskService.getTaskById(
                java.util.UUID.fromString(taskListId),
                java.util.UUID.fromString(taskId)
        ));
    }

    @PutMapping("/{task_id}")
    public TaskDto updateTask(@PathVariable("task_list_id") String taskListId,
                              @PathVariable("task_id") String taskId,
                              @RequestBody TaskDto taskDto) {
        return taskMapper.toDTO(taskService.updateTask(
                java.util.UUID.fromString(taskListId),
                java.util.UUID.fromString(taskId),
                taskMapper.fromDTO(taskDto)
        ));
    }

    @DeleteMapping("/{task_id}")
    public void deleteTask(@PathVariable("task_list_id") String taskListId,
                           @PathVariable("task_id") String taskId) {
        taskService.deleteTask(
                java.util.UUID.fromString(taskListId),
                java.util.UUID.fromString(taskId)
        );
    }
}
