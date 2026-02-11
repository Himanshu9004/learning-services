package com.learning.configure.dto;

import lombok.Data;

@Data
public class CohortSubcategoryRequest {
    private Integer categoryId;
    private Integer subCategoryId;
    private String name;
    private String slug;
    private String iconUrl;
    private String description;
    private Object value;
    private Boolean isPopular;
}

