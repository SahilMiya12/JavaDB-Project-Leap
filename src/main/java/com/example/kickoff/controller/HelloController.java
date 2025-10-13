package com.example.kickoff.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class HelloController {
   
    public String getMethod(@RequestParam String paramString){
        return new String();
    }
    @GetMapping("/hello")
    public String sayHello(){
        return "Hello Sahil,Welcome to SpringBoot";
    }
    @GetMapping("/studentinfo")
    public String getStudentInfo(){
         return ("Student Name: Sahil, course: CSE, college: SECE");      
}
}

