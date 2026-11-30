package com.example.day6_taskFlow.Controller;

import com.example.day6_taskFlow.Model.Task;
import com.example.day6_taskFlow.Service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    @Autowired
    TaskService taskService;

    @PostMapping
    public Task createTask(@RequestBody Task task)
    {
        return taskService.createTask(task);
    }

    @GetMapping
    public List<Task> getAllTasks()
    {
        return taskService.getAllTasks();
    }

    @GetMapping("/{id}")
    public Task getTaskByid(@PathVariable Long id)
    {
        return taskService.getTaskById(id);
    }

    @PutMapping("/{id}")
    public Task updateTask(@PathVariable Long id, @RequestBody Task task)
    {
        return taskService.updateTask(id, task);
    }

    @DeleteMapping("/{id}")
    public String deleteTask(@PathVariable Long id)
    {
        return taskService.deleteTask(id);
    }
}
