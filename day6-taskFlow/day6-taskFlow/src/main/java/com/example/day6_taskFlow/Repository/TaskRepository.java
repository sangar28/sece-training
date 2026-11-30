package com.example.day6_taskFlow.Repository;

import com.example.day6_taskFlow.Model.Task;
import com.example.day6_taskFlow.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByUser(User user);
}
