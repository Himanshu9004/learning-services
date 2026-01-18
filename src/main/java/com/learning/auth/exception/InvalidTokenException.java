package com.learning.auth.exception;

import com.learning.auth.model.constant.ErrorCodes;
import lombok.Getter;
import org.springframework.security.core.AuthenticationException;

/**
 * The type Invalid token exception.
 */
@Getter
public class InvalidTokenException extends AuthenticationException {
	private static final long serialVersionUID = 1L;
	private String errorCode;

	/**
	 * Instantiates a new Invalid token exception.
	 *
	 * @param errorCodes error codes
	 */
	public InvalidTokenException(ErrorCodes errorCodes) {
		super(errorCodes.getErrorMessage());
		this.errorCode = errorCodes.getErrorCode();
	}

	/**
	 * Instantiates a new Invalid token exception.
	 *
	 * @param message the message
	 */
	public InvalidTokenException(String message) {
		super(message);
	}

}
