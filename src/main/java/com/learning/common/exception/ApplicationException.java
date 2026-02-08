package com.learning.common.exception;

import com.learning.common.constant.ErrorCodes;
import lombok.Getter;

@Getter
public class ApplicationException extends RuntimeException {

  private final ErrorCodes errorCodes;

  public ApplicationException(ErrorCodes errorCodes) {
    super(errorCodes.getErrorMessage());
    this.errorCodes = errorCodes;
  }
}
