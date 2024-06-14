package com.weber.cs3230.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/health")
public class MainRestController {

    @GetMapping
    public String healthCheck() {
        return "Up and running!";
    }
}