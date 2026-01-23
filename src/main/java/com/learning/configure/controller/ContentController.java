package com.learning.configure.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/openapi/content")
@RestController
public class ContentController {

    @GetMapping
    public String getContent() {
        return "This is a protected content";
    }
}
