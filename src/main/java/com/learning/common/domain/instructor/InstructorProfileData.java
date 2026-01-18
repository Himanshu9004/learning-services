package com.learning.common.domain.instructor;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class InstructorProfileData {
    private Long id;
    private Long instructorId;
    private String firstName;
    private String lastName;
    private String displayName;
    private String email;
    private String phoneNumber;
    private String expertArea;
    private String expertise;
    private String qualification;
    private String address;
    private String biography;
    private String paymentMethods;
    private String primaryPaymentMethod;
    private LocalDateTime registrationDate;
    private Boolean deleted;
}

