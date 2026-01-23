package com.learning.auth.model.auth;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 */
@Setter
@Getter
/*
 * @see java.lang.Object#toString()
 */
@Builder
/*
 * @see java.lang.Object#toString()
 */
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class LoginResponse {

	private String jwtToken;

	private UserAuth user;

	@JsonProperty("access-token")
	private String token;
}
