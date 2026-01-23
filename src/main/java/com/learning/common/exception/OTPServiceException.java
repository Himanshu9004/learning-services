package com.learning.common.exception;

import lombok.Getter;

@Getter
public class OTPServiceException extends RuntimeException{

    private final String errorCode;

    OTPServiceException(String message, String errorCode){
        super(message);
        this.errorCode = errorCode;
    }

    OTPServiceException(String message, String errorCode, Throwable cause){
        super(message, cause);
        this.errorCode = errorCode;
    }
}
