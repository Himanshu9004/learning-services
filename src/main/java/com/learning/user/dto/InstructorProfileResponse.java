package com.learning.user.dto;

import lombok.Data;
import java.util.List;
import com.learning.common.domain.VideoData;

@Data
public class InstructorProfileResponse {
    private String userId;
    private String headline;
    private String biography;
    private VideoData introVideoUrl;
    private Integer totalExperienceYears;
    private String qualifications;
    private String currentOrganization;
    private List<String> expertiseTags;
    private List<String> teachingLanguages;
    private List<String> teachingMode;
    private String resumeUrl;
    private String linkedinProfile;
    private String verificationStatus;
    private String rejectionReason;
    private Boolean isFeatured;
}
