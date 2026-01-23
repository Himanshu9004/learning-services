package com.learning.user.controller.instructor;

import com.learning.user.dto.InstructorPriceRequest;
import com.learning.user.dto.InstructorRateResponse;
import com.learning.user.service.InstructorPriceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Instructor Price API", description = "API for managing instructor pricing")
@RestController
@RequestMapping("/api/instructors/rates")
public class InstructorPriceController {

    @Autowired
    private InstructorPriceService service;

    @Operation(summary = "Create a new instructor rate")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public InstructorRateResponse createRate(@RequestBody InstructorPriceRequest request) {
        return service.createRate(request);
    }

    @Operation(summary = "Update an existing instructor rate")
    @PutMapping("/{id}")
    public InstructorRateResponse updateRate(@PathVariable Long id, @RequestBody InstructorPriceRequest request) {
        return service.updateRate(id, request);
    }

    @Operation(summary = "Get an instructor rate by ID")
    @GetMapping("/{id}")
    public InstructorRateResponse getRate(@PathVariable Long id) {
        return service.getRate(id);
    }

    @Operation(summary = "Get all instructor rates")
    @GetMapping
    public List<InstructorRateResponse> getAllRates() {
        return service.getAllRates();
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteRate(@PathVariable Long id) {
        service.deleteRate(id);
    }
}
