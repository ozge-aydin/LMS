package com.task.lms.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/student")
public class TestControllerStudent {

    @GetMapping("/dashboard")
    public String studentDashboard() {
        return "Student ekranı";
    }
}
