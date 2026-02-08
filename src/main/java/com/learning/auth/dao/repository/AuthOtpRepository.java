package com.learning.auth.dao.repository;

import com.learning.auth.dao.entity.AuthOtp;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AuthOtpRepository extends JpaRepository<AuthOtp, Integer> {
    Optional<AuthOtp> findByPhoneNumber(String phoneNumber);

    Optional<AuthOtp> findTopByPhoneNumberOrderByCreatedAtDesc(String phoneNumber);
}
