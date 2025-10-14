package com.example.kickoff.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.kickoff.service.HelloService;



@RestController
public class HelloController {
   
    @Autowired
    private HelloService helloService;

    @GetMapping("/hello")
    public String hello() {
        return helloService.sayHello();
    }
    @Autowired
        private HelloService helloServiceGreet;

    @GetMapping("/greet")
    public String greet() {
        return helloServiceGreet.getGreeting();
}
}


