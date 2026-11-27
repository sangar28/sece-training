package com.example.day3_task.Controller;

import com.example.day3_task.Entity.Task;
import com.example.day3_task.Service.TaskService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
public class TaskController {
    @Autowired
    TaskService taskService;

    @GetMapping("/tasks")
    public List<Task> getAllTask(){
        return taskService.getAllTask();
    }

    @PostMapping("/tasks/create")
    public Task create(@RequestBody Task task){
        return taskService.createTask(task);
    }

    @DeleteMapping("/tasks/delete/{id}")
    public String delete(@PathVariable("id") Long id){
        return taskService.deleteTask(id);
    }

}
