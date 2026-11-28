package com.example.day3_task.Service;

import com.example.day3_task.Model.Student;
import com.example.day3_task.Repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    StudentRepository studentRepository;


    public List<Student> getStudentByIdAndEmail(int id, String email) {


    }
}
