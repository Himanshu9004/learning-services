package com.learning.user.dto;

import java.util.List;
import lombok.Data;

@Data
public class LearnerProfileRequest {
    private String userId;
    private String profileTag;
    private String name;
    private List<String> interests;
    private List<String> lernerLevel;

}
