package com.learning.auth.model.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserRequest {
    @NotNull
    private String userId;

    @NotBlank(message = "mobile is required")
    @Pattern(regexp = "^[0-9]{7,15}$", message = "mobile must be digits (7-15)")
    private String phoneNumber;

    @Email(message = "invalid email")
    private String email;

    private String userType;

    private Boolean whatsAppEnabled;
}
