package com.learning.auth.model.otp;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.ToString;

@ToString
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class VerifyOtpRequest {
    @JsonProperty("phone_number")
    private String phoneNumber;

    private char[] otp;
}