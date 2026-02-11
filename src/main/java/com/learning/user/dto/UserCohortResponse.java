package com.learning.user.dto;

import java.time.LocalDateTime;
import lombok.Data;

@Data
public class UserCohortResponse {
    private Long id;
    private String userId;
    private Long cohortCategoryId;
    private Long cohortSubcategoryId;
    private String slug;
    private Boolean isPrimary;
    private LocalDateTime selectedAt;
}

