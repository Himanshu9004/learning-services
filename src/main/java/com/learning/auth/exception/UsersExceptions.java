package com.learning.auth.exception;

import com.learning.auth.model.constant.ErrorCodes;
import lombok.Getter;

/**
 * Custom exception class for handling user-related exceptions.
 * Extends RuntimeException to allow unchecked exceptions.
 */

@Getter
public class UsersExceptions extends RuntimeException{


    private static final long serialVersionUID = 1L;
    private  String errorCode;

    public UsersExceptions(ErrorCodes errorCode) {
        super(errorCode.getErrorMessage());
        this.errorCode = errorCode.getErrorCode();
    }
    public UsersExceptions(String message) {
        super(message);
    }

}
