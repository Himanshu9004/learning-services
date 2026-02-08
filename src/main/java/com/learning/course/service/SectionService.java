package com.learning.course.service;

import com.learning.course.dao.entity.CourseSection;
import com.learning.course.dao.repository.SectionRepository;
import com.learning.course.dto.SectionRequest;
import com.learning.course.dto.SectionResponse;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SectionService {

    private final SectionRepository sectionRepository;

    @Autowired
    public SectionService(SectionRepository sectionRepository) {
        this.sectionRepository = sectionRepository;
    }

    public SectionResponse createSection(SectionRequest sectionRequest) {
        CourseSection section = mapToEntity(sectionRequest);
        CourseSection savedSection = sectionRepository.save(section);
        return mapToResponse(savedSection);
    }

    public List<SectionResponse> getAllSections() {
        return sectionRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public SectionResponse getSectionById(Integer id) {
        CourseSection section = sectionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Section not found"));
        return mapToResponse(section);
    }

    public SectionResponse updateSection(Integer id, SectionRequest sectionRequest) {
        CourseSection section = sectionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Section not found"));
        updateEntity(section, sectionRequest);
        CourseSection updatedSection = sectionRepository.save(section);
        return mapToResponse(updatedSection);
    }

    public void deleteSection(Integer id) {
        sectionRepository.deleteById(id);
    }

    private CourseSection mapToEntity(SectionRequest request) {
        CourseSection section = new CourseSection();
        section.setCourseId(request.getCourseId());
        section.setTitle(request.getTitle());
        section.setDescription(request.getDescription());
    /*    section.setSortOrder(request.getSortOrder());
        section.setStatus(request.getStatus());
        section.setIsActive(request.getIsActive());*/
        return section;
    }

    private SectionResponse mapToResponse(CourseSection section) {
        SectionResponse response = new SectionResponse();
        response.setId(section.getId());
        response.setCourseId(section.getCourseId());
        response.setTitle(section.getTitle());
        response.setDescription(section.getDescription());
        response.setSortOrder(section.getSortOrder());
        response.setStatus(section.getStatus());
        response.setIsActive(section.getIsActive());
        return response;
    }

    private void updateEntity(CourseSection section, SectionRequest request) {
        BeanUtils.copyProperties(request, section, getNullPropertyNames(request));
    }

    private String[] getNullPropertyNames(Object source) {
        return java.util.Arrays.stream(org.springframework.beans.BeanUtils.getPropertyDescriptors(source.getClass()))
                .map(java.beans.PropertyDescriptor::getName)
                .filter(name -> {
                    try {
                        return org.springframework.beans.BeanUtils.getPropertyDescriptor(source.getClass(), name).getReadMethod().invoke(source) == null;
                    } catch (Exception e) {
                        return false;
                    }
                })
                .toArray(String[]::new);
    }
}
