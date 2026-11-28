package com.example.day4_miniproject.Controller;

import com.example.day4_miniproject.Model.Course;
import com.example.day4_miniproject.Model.Student;
import com.example.day4_miniproject.Service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CourseController {
    @Autowired
    CourseService courseService;


    @GetMapping("/courses")
    public List<Course> getcourses() {
        return courseService.getStudent();
    }

    @GetMapping("/register")
    public List<Student> getstudent() {

        return courseService.getStudentlist();
    }
    @PostMapping("/register/")
    public String addStudent(@RequestParam("username") String username,
                             @RequestParam("useremail") String useremail,
                             @RequestParam("courseName") String coursename){
        return courseService.addStudent(username,useremail,coursename);
    }

    @PutMapping("/update/{id}")
    public String updateStudent(@PathVariable int id, @RequestBody Student student)
    {
        return courseService.updateStudent(id, student);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteStudent(@PathVariable int id)
    {
        return courseService.deleteStudent(id);
    }

}
