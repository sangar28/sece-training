package com.example.day6_taskFlow.Controller;

import com.example.day6_taskFlow.Model.User;
import com.example.day6_taskFlow.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    UserService userService;

    @PostMapping("/register")
    public String registerUser(@RequestBody User user)
    {
        return userService.registerUser(user);

    }
    @PostMapping("/login")
    public String loginUser(@RequestBody User user)
    {
        return userService.loginUser(user.getEmail(), user.getPassword());
    }
}
