package com.example.kickoff.service;

import org.springframework.stereotype.Service;

@Service
public class HelloService {
    public String sayHello() {
        return "Hello Sahil, Welcome to SpringBoot + Dependency Injection";
    }
    public String getGreeting() {
        return "Hello from HelloService!";
    }
}
