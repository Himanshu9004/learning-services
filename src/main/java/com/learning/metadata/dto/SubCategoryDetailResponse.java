package com.learning.configure.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class SubCategoryDetailResponse {
    private Integer id;
    private Integer subCategoryId;
    private String name;
    private String label;
    private String description;
    private String params;
}

