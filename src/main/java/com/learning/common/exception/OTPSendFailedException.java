package com.learning.common.exception;

import lombok.Getter;

/**
 * Exception class to raise the exception in case of otp sendOTP failure
 * @author  Mohd Nadeem
 */
@Getter
public class OTPSendFailedException extends OTPServiceException {

    private final Class sender;
    private final long phoneNumber;

    public OTPSendFailedException(String message, String errorCode, Class sender, long phoneNumber) {
        super(message, errorCode);
        this.sender = sender;
        this.phoneNumber = phoneNumber;
    }

    public OTPSendFailedException(String message, String errorCode, Class sender, long phoneNumber, Throwable cause){
        super(message, errorCode, cause);
        this.sender = sender;
        this.phoneNumber = phoneNumber;
    }
}
