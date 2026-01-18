package com.learning.auth.model;

import lombok.Builder;
import lombok.Data;
import lombok.ToString;

@Data
@Builder
@ToString
public class UserSession {
   private User user;
   private String jwtToken;
}