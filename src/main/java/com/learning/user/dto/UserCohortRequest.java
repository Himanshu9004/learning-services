package com.learning.user.dto;

import lombok.Data;

@Data
public class UserCohortRequest {
    private String userId;
    private Long cohortCategoryId;
    private Long cohortSubcategoryId;
    private String slug;
    private Boolean isPrimary;
}

