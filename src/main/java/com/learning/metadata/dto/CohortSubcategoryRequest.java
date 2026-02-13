package com.learning.configure.dto;

import lombok.Data;

@Data
public class CohortSubcategoryRequest {
    private Integer cohortCategoryId;
    private Integer subCategoryId;
    private String name;
    private String slug;
    private String iconUrl;
    private String description;
    private Object optionValue;
    private Boolean isPopular;
    private Boolean ordering;
}

