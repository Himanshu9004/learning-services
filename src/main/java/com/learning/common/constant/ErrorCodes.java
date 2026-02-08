package com.learning.common.constant;

import lombok.Getter;

@Getter
public enum ErrorCodes {
	/*
	 * Authorization custom error messages
	 */
	TOKEN_MISSING_IN_REQ("Authorization token missing in request's header or cookie."),
	UN_AUTHORIZED_ACCESS("Unauthorized Request."),
	INVALID_JWT_TOKEN("Authorization token is Invalid"),
	APP_USER_NOT_FOUND("Application request is not authorized."),
	USER_NOT_FOUND("User not found."),
    VIDEO_UPLOAD_NOT_SUPPORT("Video upload not supported");

	private final String errorMessage;
	private final String errorCode;
	
	ErrorCodes(String errorMessage){
		this.errorMessage = errorMessage;
		this.errorCode = this.name();
	}
	
}