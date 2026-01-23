package com.learning.common.exception;

import com.learning.common.constant.ErrorCodes;
import lombok.Getter;

@Getter
public class AuthTokenException extends RuntimeException {

  private ErrorCodes errorCodes;

  public AuthTokenException(ErrorCodes  errorCodes) {
    super(errorCodes.getErrorMessage());
    this.errorCodes=errorCodes;
  }
}