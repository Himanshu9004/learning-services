package com.learning.auth.model.auth;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.annotation.Nonnull;
import lombok.Data;

@Data
public class TokenRequest {
  @Nonnull
  @JsonProperty("phone_number")
  private Long phoneNumber;

  @JsonProperty("user_name")
  private String name;

  @JsonProperty("user_email")
  private String email;

  @JsonProperty("source")
  private String source;
}
