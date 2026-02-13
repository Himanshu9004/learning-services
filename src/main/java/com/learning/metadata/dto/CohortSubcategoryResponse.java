package com.learning.configure.dto;

import lombok.Data;

@Data
public class CohortSubcategoryResponse {
    private Integer id;
    private Integer categoryId;
    private Integer subCategoryId;
    private String name;
    private String slug;
    private String iconUrl;
    private String description;
    private Object option_value;
    private Boolean isPopular;
}

