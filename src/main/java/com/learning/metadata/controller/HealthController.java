package com.learning.configure.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {

    @GetMapping("public/health")
    public Object healthCheck() {
        return "OK";
    }
}
