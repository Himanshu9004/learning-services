package com.learning.configure.controller;

import com.learning.configure.service.ConfigDataService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@Tag(name = "Config Data", description = "APIs for fetching configuration data")
@RequestMapping("api/config/data/")
@RestController
public class ConfigDataController {

    @Autowired
    private ConfigDataService configDataService;

    @Operation(summary = "Get protected content", description = "Returns a protected content string")
    @GetMapping
    public String getContent() {
        return "This is a protected content";
    }

    @Operation(summary = "Get profile configuration options", description = "Fetches profile, social link, and topic options")
    @GetMapping("/profile-options")
    public Map<String, Object> profileConfigOptions() {
        return configDataService.profileConfigOptions();
    }
}
