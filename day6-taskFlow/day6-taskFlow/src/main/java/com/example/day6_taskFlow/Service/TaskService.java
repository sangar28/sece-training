package com.example.day6_taskFlow.Service;

import com.example.day6_taskFlow.Model.Task;
import com.example.day6_taskFlow.Repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TaskService {

    @Autowired
    TaskRepository taskRepository;
    public Task createTask(Task task) {
        return  taskRepository.save(task);
    }

    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    public Task getTaskById(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task Not found!"));
    }

    public Task updateTask(Long id, Task task) {
        Task existingTask = getTaskById(id);

        existingTask.setTitle(task.getTitle());
        existingTask.setDescription(task.getDescription());
        existingTask.setDueDate(task.getDueDate());
        return taskRepository.save(existingTask);

    }

    public String deleteTask(Long id) {
        Task task = getTaskById(id);

        taskRepository.delete(task);
        return "Deleted Successfully";
    }
}
