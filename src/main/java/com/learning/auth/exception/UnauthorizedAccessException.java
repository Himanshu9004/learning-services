package com.learning.auth.exception;

import com.learning.auth.model.constant.ErrorCodes;
import lombok.Getter;
import org.springframework.security.core.AuthenticationException;

@Getter
public class UnauthorizedAccessException extends AuthenticationException {
	private static final long serialVersionUID = 1L;
	private String errorCode;
	/**
	 * @param errorCodes the error codes
	 */
	public UnauthorizedAccessException(ErrorCodes errorCodes) {
		super(errorCodes.getErrorMessage());
		this.errorCode = errorCodes.getErrorCode();
	}
	public UnauthorizedAccessException(String message) {
		super(message);
	}

}
