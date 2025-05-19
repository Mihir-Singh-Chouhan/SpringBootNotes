package com.example.restAPI.controller;

import com.example.restAPI.service.HealthCheckService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthCheck {

    @Autowired
    public HealthCheckService obj;

    @GetMapping("/check")
    public String getHealthCheckAPI(){
        return obj.getHealth();
    }
}
