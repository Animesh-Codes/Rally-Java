package com.devtron.rally.controllers;

import com.devtron.rally.domain.dto.TaskListDto;
import com.devtron.rally.mapper.TaskListMapper;
import com.devtron.rally.mapper.impl.TaskListMapperImpl;
import com.devtron.rally.services.TaskListService;
import com.devtron.rally.services.impl.TaskListServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/task-lists")
public class TaskListController {

    @Autowired
    private TaskListService taskListService;

    @Autowired
    private TaskListMapper taskListMapper;

    @GetMapping
    public List<TaskListDto> getAllTaskLists() {
        // Implementation to fetch and return all task lists
        return taskListService.getAllTaskLists().stream().map(tasklist -> taskListMapper.fromTaskListToDto(tasklist)).toList();
      // Placeholder return
    }

    @PostMapping
    public TaskListDto createTaskList(@RequestBody TaskListDto taskListDto) {
        // Implementation to create a new task list
        return taskListMapper.fromTaskListToDto(taskListService.createTaskList(taskListMapper.fromDtoToTaskList(taskListDto)));
        // Placeholder return
    }

    @GetMapping("/{task_list_id}")
    public TaskListDto getTaskListById(@PathVariable("task_list_id") String id){
        return taskListService.getTaskListById(java.util.UUID.fromString(id))
                .map(taskList -> taskListMapper.fromTaskListToDto(taskList))
                .orElse(null);
    }

    @PutMapping("/{task_list_id}")
    public TaskListDto updateTaskList(@PathVariable("task_list_id") String id, @RequestBody TaskListDto taskListDto) {
        // Implementation to update an existing task list
        return taskListMapper.fromTaskListToDto(taskListService.updateTaskList(java.util.UUID.fromString(id), taskListMapper.fromDtoToTaskList(taskListDto)));
        // Placeholder return

    }
    @DeleteMapping("/{task_list_id}")
    public void deleteTaskList(@PathVariable("task_list_id") String id) {
        // Implementation to delete a task list
        taskListService.deleteTaskList(java.util.UUID.fromString(id));
    }

}
