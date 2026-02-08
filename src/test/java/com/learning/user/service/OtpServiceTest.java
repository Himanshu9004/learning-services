package com.learning.user.service;

import com.learning.auth.service.AuthOtpService;
import com.learning.common.utility.SmsSender;
import com.learning.auth.dao.repository.AuthOtpRepository;
import com.learning.auth.dao.repository.UserLoginRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

public class OtpServiceTest {

    private AuthOtpRepository otpRepository;
    private UserLoginRepository userRepository;
    private SmsSender smsSender;
    private AuthOtpService otpService;

/*    @BeforeEach
    void setup() {
        otpRepository = mock(AuthOtpRepository.class);
        userRepository = mock(UserLoginRepository.class);
        smsSender = mock(SmsSender.class);
        otpService = new AuthOtpService(otpRepository, userRepository, smsSender);
    }

    @Test
    void createOtp_generatesAndSends() {
        when(userRepository.findById(anyInt())).thenReturn(Optional.ofNullable(null));
        // for simplicity, prevent exception by stubbing exists
        // Actually verify behavior: since userRepository.findById returns empty, createOtp should throw
        assertThrows(RuntimeException.class, () -> otpService.createOtp(1, "LOGIN"));
    }*/
}

