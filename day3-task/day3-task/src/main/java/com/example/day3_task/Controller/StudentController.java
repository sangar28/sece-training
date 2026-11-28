package com.example.day3_task.Controller;


import com.example.day3_task.Model.Student;
import com.example.day3_task.Service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class StudentController {

    @Autowired
    StudentService studentService;

    @GetMapping
    public List<Student> getStudentByIdAndEmail(@Param("id") int id, @Param("email") String email)
    {
        return studentService.getStudentByIdAndEmail(id, email);
    }
}
