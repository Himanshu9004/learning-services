package com.learning.enrollment.service;

import com.learning.enrollment.entity.SessionRecordingEntity;
import com.learning.enrollment.repository.SessionRecordingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class SessionRecordingService {

    @Autowired
    private SessionRecordingRepository repository;

    public SessionRecordingEntity createRecording(SessionRecordingEntity recording) {
        return repository.save(recording);
    }

    public SessionRecordingEntity updateRecording(Long id, SessionRecordingEntity recording) {
        SessionRecordingEntity existingRecording = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Recording not found"));
        recording.setId(existingRecording.getId());
        return repository.save(recording);
    }

    public SessionRecordingEntity getRecording(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Recording not found"));
    }

    public List<SessionRecordingEntity> getAllRecordings() {
        return repository.findAll();
    }

    public void deleteRecording(Long id) {
        SessionRecordingEntity recording = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Recording not found"));
        repository.delete(recording);
    }
}
