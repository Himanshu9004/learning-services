package com.learning.user.dto;

import com.learning.common.domain.Params;
import lombok.Data;

import java.util.List;

@Data
public class UserProfileResponse {
    private Integer userId;
    private String firstName;
    private String lastName;
    private String username;
    private String email;
    private String profilePic;
    private String headline;
    private String biography;
    private String lang;
    private String userType;
    private List<Params> profileData;
    private List<Params> socialLinks;
    private List<Params> areasOfInterest;
    private String city;
    private String state;
    private String country;
}
