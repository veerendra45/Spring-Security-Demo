package com.example.DemoSecurity.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;

@RestController
public class HomeController {

    @RequestMapping("/")
    public String greet(HttpServletRequest server){
        return "Its time for security...  " + server.getSession().getId();
    }
}
