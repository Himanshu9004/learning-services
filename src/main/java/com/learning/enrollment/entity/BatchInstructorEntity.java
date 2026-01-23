package com.learning.enrollment.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "batch_instructors")
public class BatchInstructorEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "batch_id", nullable = false)
    private Integer batchId;

    @Column(name = "instructor_id", nullable = false, length = 100)
    private String instructorId;

    @Enumerated(EnumType.STRING)
    @Column(name = "role", columnDefinition = "ENUM('PRIMARY', 'ASSISTANT', 'GUEST') DEFAULT 'PRIMARY'")
    private Role role;

    @Column(name = "is_visible", nullable = false)
    private Boolean isVisible;

    public enum Role {
        PRIMARY, ASSISTANT, GUEST
    }
}
