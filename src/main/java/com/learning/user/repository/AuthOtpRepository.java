package com.learning.user.repository;

import com.learning.user.entity.AuthOtpEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AuthOtpRepository extends JpaRepository<AuthOtpEntity, Long> {
    Optional<AuthOtpEntity> findTopByUserIdAndOtpCodeAndIsUsedFalseOrderByCreatedAtDesc(Integer userId, String otpCode);
    Optional<AuthOtpEntity> findTopByPhoneNumberAndOtpCodeAndIsUsedFalseOrderByCreatedAtDesc(String phoneNumber, String otpCode);
}
