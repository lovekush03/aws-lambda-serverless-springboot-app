package org.example.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthCheckController {
    @GetMapping
    public String welcomeMessage() {
        return "Hello World...";
    }

    @GetMapping("/{name}")
    public String welcomeMessageByName(@PathVariable String name) {
        return "Hello World " + name + "...";
    }
}
