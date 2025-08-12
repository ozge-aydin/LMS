package com.task.lms.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin")
public class TestControllerAdmin {

    @GetMapping("/dashboard")
    public String adminDashboard() {
        return "Admin ekranı";
    }
}
