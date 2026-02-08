package com.learning.user.dto;

import com.learning.common.domain.Params;
import lombok.Data;

import java.util.List;

@Data
public class UserProfileRequest {
    private String firstName;
    private String lastName;
    private String emailId;
    private String username;
    //private String profilePic;
    private String headline;
    private String biography;
    private String lang;
    private String userType;
    private List<Params> profileData;
    private List<Params> areasOfInterest;
    private List<Params> socialLinks;
    private String city;
    private String state;
    private String country;
}
