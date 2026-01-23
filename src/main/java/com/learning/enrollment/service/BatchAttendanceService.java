package com.learning.enrollment.service;

import com.learning.enrollment.entity.BatchAttendanceEntity;
import com.learning.enrollment.repository.BatchAttendanceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class BatchAttendanceService {

    @Autowired
    private BatchAttendanceRepository repository;

    public BatchAttendanceEntity createAttendance(BatchAttendanceEntity attendance) {
        return repository.save(attendance);
    }

    public BatchAttendanceEntity updateAttendance(Long id, BatchAttendanceEntity attendance) {
        BatchAttendanceEntity existingAttendance = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Attendance record not found"));
        attendance.setId(existingAttendance.getId());
        return repository.save(attendance);
    }

    public BatchAttendanceEntity getAttendance(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Attendance record not found"));
    }

    public List<BatchAttendanceEntity> getAllAttendances() {
        return repository.findAll();
    }

    public void deleteAttendance(Long id) {
        BatchAttendanceEntity attendance = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Attendance record not found"));
        repository.delete(attendance);
    }
}
