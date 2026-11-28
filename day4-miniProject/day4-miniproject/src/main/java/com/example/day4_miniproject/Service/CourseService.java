package com.example.day4_miniproject.Service;

import com.example.day4_miniproject.Model.Course;
import com.example.day4_miniproject.Model.Student;
import com.example.day4_miniproject.Repository.CourseRepository;
import com.example.day4_miniproject.Repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {
    @Autowired
    CourseRepository courseRepository;

    @Autowired
    StudentRepository studentRepository;
    public List<Course> getStudent() {
        return courseRepository.findAll();
    }

    public List<Student> getStudentlist() {
        return studentRepository.findAll();
    }

    public String addStudent(String userName, String userEmail, String courseName) {
        Student studentRegister=new Student(userName,userEmail,courseName);
        studentRepository.save(studentRegister);
        return "done";
    }
}
