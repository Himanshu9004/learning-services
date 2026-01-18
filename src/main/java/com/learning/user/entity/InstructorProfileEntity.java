package com.learning.user.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "instructor_profile")
public class InstructorProfileEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "instructor_id", nullable = false)
    private Long instructorId;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "last_name")
    private String lastName;

    @Column(name = "display_name")
    private String displayName;

    @Column(name = "email", unique = true)
    private String email;

    @Column(name = "phone_number", unique = true)
    private String phoneNumber;

    @Column(name = "expert_area")
    private String expertArea;

    @Column(name = "expertise")
    private String expertise;

    @Column(name = "qualification")
    private String qualification;

    @Column(name = "address")
    private String address;

    @Column(name = "biography")
    private String biography;

    @Column(name = "payment_methods")
    private String paymentMethods;

    @Column(name = "primary_payment_method")
    private String primaryPaymentMethod;

    @Column(name = "registration_date")
    private LocalDateTime registrationDate;

    @Column(name = "deleted")
    private Boolean deleted = false;
}

