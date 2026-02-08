package com.learning.user.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
public class LearnerProfileResponse extends UserProfileResponse {
    private String profileTag;
    private String name;
    private List<String> lernerLevel;
}
