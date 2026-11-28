package com.example.day4_springSecurity;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

@RestController

public class Controller {

    @Autowired
    StudentService studentService;

    @GetMapping("/home")
    public String home()
    {
        return "Home!";
    }

    @GetMapping("/about")
    public String about()
    {
        return "about!";
    }

    @GetMapping("/logout")
    public String Logout()
    {
        return "logout!";
    }

    @GetMapping("/csrfToken")
    public CsrfToken getToken(HttpServletRequest request)
    {
        return (CsrfToken) request.getAttribute("_csrf");
    }

    @PostMapping("/create")
    public String addName(@RequestBody Student student)
    {
        return StudentService.addStudent(student);

    }

    @PutMapping("/update")
    public String updateName(Student student){
        return StudentService.updateName(student);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteStudent(@RequestParam int id)
    {
        return StudentService.deleteStudent(id);
    }
}
