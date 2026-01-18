package com.learning.user.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ProfileRequest {
    @NotNull
    private Integer userId;

    @Size(max = 100)
    private String firstName;

    @Size(max = 100)
    private String lastName;

    @Size(max = 100)
    private String displayName;

    private String profilePic;

    private String bio;

    private String params;

    private String city;
    private String state;
    private String country;
}

