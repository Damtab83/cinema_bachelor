package com.dam.cinema;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/hello")
public class TestingContoller {
    @GetMapping
    public String hello() {
        System.out.println("Test");

        return "Hello, ça marche !";
    }
}
