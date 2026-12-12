package com.example.demo;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
public class HelloController {

    @GetMapping("/")
    public String hello() {
        log.info("Home endpoint accessed");
        log.warn("This is a warning message");
        log.error("This is an error message");

        return "Hello! Spring Boot is working.";
    }

    @GetMapping("/user")
    public String getUser() {
        log.info("User API accessed");

        return "User: Om.P.C, Role: Software Developer";
    }
}
