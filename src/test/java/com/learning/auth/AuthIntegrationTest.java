package com.learning.auth;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.learning.auth.model.auth.LoginResponse;
import com.learning.common.domain.ApiResponse;
import com.learning.auth.model.otp.VerifyOtpRequest;
import com.learning.auth.service.AuthOtpService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class AuthIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AuthOtpService otpService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void loginWithOtp_andAccessProtectedEndpoint() throws Exception {
        // Arrange: mock OTP verify to return a LoginResponse with a token "test-token"
        LoginResponse lr = new LoginResponse();
        lr.setJwtToken("test-token");
        ApiResponse<LoginResponse> resp = new ApiResponse<>();
        resp.setResponsePayload(lr);
        resp.setResultCode((byte)0);
        when(otpService.verifyOTP(any(VerifyOtpRequest.class))).thenReturn(resp);

        VerifyOtpRequest req = new VerifyOtpRequest();
        req.setPhoneNumber("9999999999");
        // act: call login/verify
        mockMvc.perform(post("/api/auth/login/verify")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk());

        // Now access protected endpoint using test-security user (bypass token validation for this unit test)
        mockMvc.perform(get("/api/test/protected").with(user("testuser").roles("USER")))
                .andExpect(status().isOk())
                .andExpect(content().string("protected"));
    }

    @Configuration
    static class TestConfig {
        // Provide a simple controller for protected endpoint
        @RestController
        static class TestController {
            @GetMapping("/api/test/protected")
            public String protectedEndpoint() {
                return "protected";
            }
        }

        // no test filter needed: use SecurityMockMvcRequestPostProcessors.user(...) when calling protected endpoints
    }
}
