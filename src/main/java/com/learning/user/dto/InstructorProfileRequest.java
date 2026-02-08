package com.learning.user.dto;

import com.learning.common.domain.VideoData;
import java.util.List;
import lombok.Data;

@Data
public class InstructorProfileRequest {
    private VideoData introVideoUrl;
    private Integer totalExperienceYears;
    private List<String> expertiseTags;
    private List<String> teachingLanguages;
    private List<String> teachingMode;
    private String verificationStatus;
    private String rejectionReason;
    private Boolean isFeatured;
}
