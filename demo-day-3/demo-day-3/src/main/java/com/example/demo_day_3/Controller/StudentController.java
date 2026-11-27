package com.example.demo_day_3.Controller;

import com.example.demo_day_3.Service.StudentService;
import com.example.demo_day_3.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class StudentController {
    @Autowired
    StudentService studentService;
    @GetMapping("/home")
    public String display(){
        return "Hello world";
    }

    @GetMapping("/about")
    public String about()
    {
        return "this is about page!";
    }

    @PostMapping("/createStudents")
    public String createStudents(@RequestBody Student student)
    {


        return StudentService.createStudent(student);
    }

    @GetMapping("/students/{id}")
    public Student getStudentById(@PathVariable int id)
    {

        return  StudentService.getStudentById(id);
    }

    @PutMapping("/change/{id}")
    public String changeStudent(@RequestBody Student student){
        return StudentService.changeStudent(student);
    }

}
