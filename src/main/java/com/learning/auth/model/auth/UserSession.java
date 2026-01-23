package com.learning.auth.model.auth;

import lombok.Builder;
import lombok.Data;
import lombok.ToString;

@Data
@Builder
@ToString
public class UserSession {
   private UserAuth user;
   private String jwtToken;
}