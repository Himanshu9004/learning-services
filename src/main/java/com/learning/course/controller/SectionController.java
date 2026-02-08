package com.learning.course.controller;

import com.learning.course.dto.SectionRequest;
import com.learning.course.dto.SectionResponse;
import com.learning.course.service.SectionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Section API", description = "API for managing sections")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/sections")
public class SectionController {

    private final SectionService sectionService;

    @Operation(summary = "Create a new section")
    @PostMapping
    public SectionResponse createSection(@RequestBody SectionRequest sectionRequest) {
        return sectionService.createSection(sectionRequest);
    }

    @Operation(summary = "Get all sections")
    @GetMapping
    public List<SectionResponse> getAllSections() {
        return sectionService.getAllSections();
    }

    @Operation(summary = "Get a section by ID")
    @GetMapping("/{id}")
    public SectionResponse getSectionById(@PathVariable Integer id) {
        return sectionService.getSectionById(id);
    }

    @Operation(summary = "Update a section")
    @PutMapping("/{id}")
    public SectionResponse updateSection(@PathVariable Integer id, @RequestBody SectionRequest sectionRequest) {
        return sectionService.updateSection(id, sectionRequest);
    }

    @Operation(summary = "Delete a section")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSection(@PathVariable Integer id) {
        sectionService.deleteSection(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
