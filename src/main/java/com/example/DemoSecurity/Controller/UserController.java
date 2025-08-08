package com.example.DemoSecurity.Controller;

import com.example.DemoSecurity.Model.Users;
import com.example.DemoSecurity.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @Autowired
    private UserService userservice;

    @PostMapping("/register")
    public Users register(@RequestBody Users user){
        return userservice.register(user);
    }

    @PostMapping("/login")
    public String login(@RequestBody Users user){
        System.out.println(user);
        return userservice.verify(user);
    }
}
