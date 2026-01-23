package com.learning.course.controller;

import com.learning.course.dto.SectionRequest;
import com.learning.course.dto.SectionResponse;
import com.learning.course.service.SectionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Section API", description = "API for managing sections")
@RestController
@RequestMapping("/api/sections")
public class SectionController {

    private final SectionService sectionService;

    @Autowired
    public SectionController(SectionService sectionService) {
        this.sectionService = sectionService;
    }

    @Operation(summary = "Create a new section")
    @PostMapping
    public ResponseEntity<SectionResponse> createSection(@RequestBody SectionRequest sectionRequest) {
        SectionResponse createdSection = sectionService.createSection(sectionRequest);
        return new ResponseEntity<>(createdSection, HttpStatus.CREATED);
    }

    @Operation(summary = "Get all sections")
    @GetMapping
    public ResponseEntity<List<SectionResponse>> getAllSections() {
        List<SectionResponse> sections = sectionService.getAllSections();
        return new ResponseEntity<>(sections, HttpStatus.OK);
    }

    @Operation(summary = "Get a section by ID")
    @GetMapping("/{id}")
    public ResponseEntity<SectionResponse> getSectionById(@PathVariable Integer id) {
        SectionResponse section = sectionService.getSectionById(id);
        return new ResponseEntity<>(section, HttpStatus.OK);
    }

    @Operation(summary = "Update a section")
    @PutMapping("/{id}")
    public ResponseEntity<SectionResponse> updateSection(@PathVariable Integer id, @RequestBody SectionRequest sectionRequest) {
        SectionResponse updatedSection = sectionService.updateSection(id, sectionRequest);
        return new ResponseEntity<>(updatedSection, HttpStatus.OK);
    }

    @Operation(summary = "Delete a section")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSection(@PathVariable Integer id) {
        sectionService.deleteSection(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
