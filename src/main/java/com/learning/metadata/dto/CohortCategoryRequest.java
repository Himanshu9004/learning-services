package com.learning.configure.dto;

import lombok.Data;

@Data
public class CohortCategoryRequest {
    private Integer businessId;
    private Integer categoryId;
    private String name;
    private String slug;
    private String iconUrl;
    private String description;
    private Boolean isPopular;
    private Integer ordering;
}

