package com.learning.user.dto;

import lombok.Data;

@Data
public class LearnerProfileRequest {
    private String userId;
    private String profileTag;
    private String name;
    private String profilePic;
    private String headline;
    private String profileType;
    private String profileData;
    private String interests;
    private String preferredLang;
    private Boolean isActive;
}
