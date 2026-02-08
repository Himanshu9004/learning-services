package com.learning.course.service;

import com.learning.course.dao.entity.CourseLesson;
import com.learning.course.dao.repository.LessonRepository;
import com.learning.course.dto.LessonRequest;
import com.learning.course.dto.LessonResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class LessonService {

    private final LessonRepository lessonRepository;

    @Autowired
    public LessonService(LessonRepository lessonRepository) {
        this.lessonRepository = lessonRepository;
    }

    public LessonResponse createLesson(LessonRequest lessonRequest) {
        CourseLesson lesson = mapToEntity(lessonRequest);
        CourseLesson savedLesson = lessonRepository.save(lesson);
        return mapToResponse(savedLesson);
    }

    public List<LessonResponse> getAllLessons() {
        return lessonRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public LessonResponse getLessonById(Integer id) {
        CourseLesson lesson = lessonRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Lesson not found"));
        return mapToResponse(lesson);
    }

    public LessonResponse updateLesson(Integer id, LessonRequest lessonRequest) {
        CourseLesson lesson = lessonRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Lesson not found"));
        updateEntity(lesson, lessonRequest);
        CourseLesson updatedLesson = lessonRepository.save(lesson);
        return mapToResponse(updatedLesson);
    }

    public void deleteLesson(Integer id) {
        lessonRepository.deleteById(id);
    }

    private CourseLesson mapToEntity(LessonRequest request) {
        CourseLesson lesson = new CourseLesson();
        lesson.setSectionId(request.getSectionId());
        lesson.setCourseId(request.getCourseId());
        lesson.setTitle(request.getTitle());
        lesson.setContentType(request.getContentType());
      //  lesson.setContent(request.getContent());
        lesson.setDurationSeconds(request.getDurationSeconds());
       /* lesson.setStatus(request.getStatus());
        lesson.setIsPreview(request.getIsPreview());
        lesson.setIsActive(request.getIsActive());*/
        return lesson;
    }

    private LessonResponse mapToResponse(CourseLesson lesson) {
        LessonResponse response = new LessonResponse();
        response.setId(lesson.getId());
        response.setSectionId(lesson.getSectionId());
        response.setCourseId(lesson.getCourseId());
        response.setTitle(lesson.getTitle());
        response.setContentType(lesson.getContentType());
       // response.setContent(lesson.getContent());
        response.setDurationSeconds(lesson.getDurationSeconds());
        response.setStatus(lesson.getStatus());
        response.setIsPreview(lesson.getIsPreview());
        response.setIsActive(lesson.getIsActive());
        return response;
    }

    private void updateEntity(CourseLesson lesson, LessonRequest request) {
        lesson.setSectionId(request.getSectionId());
        lesson.setCourseId(request.getCourseId());
        lesson.setTitle(request.getTitle());
        lesson.setContentType(request.getContentType());
      //  lesson.setContent(request.getContent());
        lesson.setDurationSeconds(request.getDurationSeconds());
        /*lesson.setStatus(request.getStatus());
        lesson.setIsPreview(request.getIsPreview());
        lesson.setIsActive(request.getIsActive());*/
    }
}
