package com.learning.user.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class UserRequest {
    @NotBlank(message = "mobile is required")
    @Pattern(regexp = "^[0-9]{7,15}$", message = "mobile must be digits (7-15)")
    private String mobile;

    @Email(message = "invalid email")
    private String email;
}
