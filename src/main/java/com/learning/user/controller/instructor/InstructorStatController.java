package com.learning.user.controller.instructor;

import com.learning.user.dto.InstructorStatResponse;
import com.learning.user.service.InstructorStatService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Instructor Stats API", description = "API for managing instructor statistics")
@RestController
@RequestMapping("/api/instructors/stats")
public class InstructorStatController {

    @Autowired
    private InstructorStatService service;

    @Operation(summary = "Get instructor stats by user ID")
    @GetMapping("/{userId}")
    public InstructorStatResponse getStats(@PathVariable String userId) {
        return service.getStats(userId);
    }
}
