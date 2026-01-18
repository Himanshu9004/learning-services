package com.learning.auth.exception;

import com.learning.auth.model.constant.ErrorCodes;
import lombok.Getter;

@Getter
public class InvalidSourceException  extends RuntimeException {

  private ErrorCodes errorCodes;

  public InvalidSourceException(ErrorCodes errorCodes) {
    super(errorCodes.getErrorMessage());
    this.errorCodes = errorCodes;
  }
}
