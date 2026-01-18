package com.learning.user.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class AddressResponse {
    private Integer id;
    private Integer userId;
    private String addressType;
    private Boolean isDefault;
    private String addressLine1;
    private String addressLine2;
    private String landmark;
    private String city;
    private String state;
    private String postalCode;
    private String country;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

