package com.learning.user.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class AddressRequest {
    @NotNull
    private Integer userId;
    @Size(max = 50)
    private String addressType;
    private Boolean isDefault;
    @NotNull
    @Size(max = 255)
    private String addressLine1;
    @Size(max = 255)
    private String addressLine2;
    private String landmark;

    private String city;
    private String state;

    @Size(max = 20)
    private String postalCode;

    private String country;
}
