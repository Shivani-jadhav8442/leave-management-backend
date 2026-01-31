package com.company.leave.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.company.leave.entity.Task;
import com.company.leave.service.TaskService;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin("*")
public class TaskController {

    @Autowired
    private TaskService taskService;

    @PostMapping("/add")
    public Task add(@RequestBody Task task) {
        return taskService.addTask(task);
    }

    @GetMapping("/user/{id}")
    public List<Task> getTasks(@PathVariable Long id) {
        return taskService.getTasks(id);
    }
}
