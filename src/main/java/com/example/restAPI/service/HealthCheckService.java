package com.example.restAPI.service;

import org.springframework.stereotype.Service;

@Service
public class HealthCheckService {

    public String getHealth(){
        return "Working Fine";
    }
}
