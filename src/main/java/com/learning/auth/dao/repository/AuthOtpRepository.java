package com.learning.auth.dao.repository;

import com.learning.auth.dao.entity.AuthOtpEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AuthOtpRepository extends JpaRepository<AuthOtpEntity, Integer> {
    Optional<AuthOtpEntity> findTopByUserIdAndOtpCodeAndIsUsedFalseOrderByCreatedAtDesc(String userId, String otpCode);
    Optional<AuthOtpEntity> findTopByPhoneNumberAndOtpCodeAndIsUsedFalseOrderByCreatedAtDesc(String phoneNumber, String otpCode);
}
