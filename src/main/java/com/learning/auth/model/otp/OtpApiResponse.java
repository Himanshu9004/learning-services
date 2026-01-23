package com.learning.auth.model.otp;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class OtpApiResponse {

    @JsonProperty("phone_number")
    private String phoneNumber;

    private String message;

}