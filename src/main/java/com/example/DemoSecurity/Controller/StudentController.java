package com.example.DemoSecurity.Controller;

import com.example.DemoSecurity.Model.Student;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class StudentController {

    private List<Student> students = new ArrayList<>(List.of(
            new Student(1, "veera", 21),
            new Student(2, "udanthi", 6)
    ));

    @GetMapping("/students")
    public List<Student> getStudentsList(){
        return students;
    }
    
    @GetMapping("/csrf-token")
    public CsrfToken getCsrfToken(HttpServletRequest request){
        return (CsrfToken) request.getAttribute("_csrf");
    }

    @PostMapping ("/students")
    public  Student addStudent(@RequestBody Student student){
        students.add(student);
        return student;
    }
}
