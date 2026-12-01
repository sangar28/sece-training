package com.example.day6_taskFlow.Service;

import com.example.day6_taskFlow.Model.Task;
import com.example.day6_taskFlow.Model.User;
import com.example.day6_taskFlow.Repository.TaskRepository;
import com.example.day6_taskFlow.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TaskService {

    @Autowired
    TaskRepository taskRepository;

    @Autowired
    UserRepository userRepository;
    public Task createTask(Task task) {

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        User user = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User Not Found!"));

        task.setUser(user);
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
