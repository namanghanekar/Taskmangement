package com.example.taskmangement.controller;


import com.example.taskmangement.entity.Task;
import com.example.taskmangement.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    @PostMapping
    public Task create(@RequestBody Task task, Authentication authentication) {
        String email = authentication.getName();
        return taskService.createTask(task, email);
    }

    @GetMapping
    public List<Task> get(Authentication authentication) {
        String email = authentication.getName();
        return taskService.getTasks(email);
    }

    @PutMapping("/{id}")
    public Task update(@PathVariable Long id, @RequestBody Task task) {
        return taskService.updateTask(id, task);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        taskService.deleteTask(id);
        return "Deleted Successfully";
    }
    @PatchMapping("/{id}")
    public Task patchTask(@PathVariable Long id,
                          @RequestBody Map<String, Object> updates) {

        return taskService.patchTask(id, updates);
    }

}
