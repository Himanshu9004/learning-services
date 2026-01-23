package com.learning.auth.model;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class RoleResponse {
    private Integer id;
    private String name;
    private String description;
}

