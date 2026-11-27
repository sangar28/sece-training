package com.example.day3_task.Service;

import com.example.day3_task.Entity.Task;
import com.example.day3_task.Repository.TaskRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;

    public List<Task> getAllTask() {
        return taskRepository.findAll();
    }

    public Task createTask(Task task) {
        return taskRepository.save(task);
    }


    public String deleteTask(Long id) {
        taskRepository.deleteById(id);
        return "deleted Successfully!";
    }
}