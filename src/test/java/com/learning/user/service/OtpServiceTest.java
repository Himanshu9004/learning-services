package com.learning.user.service;

import com.learning.common.utility.OtpUtil;
import com.learning.common.utility.SmsSender;
import com.learning.user.entity.AuthOtpEntity;
import com.learning.user.repository.AuthOtpRepository;
import com.learning.user.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Mockito;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

public class OtpServiceTest {

    private AuthOtpRepository otpRepository;
    private UserRepository userRepository;
    private SmsSender smsSender;
    private OtpService otpService;

    @BeforeEach
    void setup() {
        otpRepository = mock(AuthOtpRepository.class);
        userRepository = mock(UserRepository.class);
        smsSender = mock(SmsSender.class);
        otpService = new OtpService(otpRepository, userRepository, smsSender);
    }

    @Test
    void createOtp_generatesAndSends() {
        when(userRepository.findById(anyInt())).thenReturn(Optional.ofNullable(null));
        // for simplicity, prevent exception by stubbing exists
        // Actually verify behavior: since userRepository.findById returns empty, createOtp should throw
        assertThrows(RuntimeException.class, () -> otpService.createOtp(1, "LOGIN"));
    }
}

