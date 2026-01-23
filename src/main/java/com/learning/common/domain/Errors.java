package com.learning.common.domain;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

/**
 * Errors which are thrown in API calls
 */
@Data
@Builder
@AllArgsConstructor
public class Errors {

	@JsonProperty("error_message")
	private String errorMessage;

	@JsonProperty("error_code")
	private String errorCode;
	
}
