package com.example.day3_task.Repository;

import com.example.day3_task.Model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Integer> {

    @Query(value = "SELECT * FROM Student WHERE id =: id AND email =: email")
    List<Student> findByIdAndEmail(@RequestParam("id") int id, @RequestParam("email") String email);
}
