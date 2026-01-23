package com.learning.common.exception;

import com.learning.common.constant.ErrorCodes;
import lombok.Getter;

@Getter
public class InvalidSourceException  extends RuntimeException {

  private ErrorCodes errorCodes;

  public InvalidSourceException(ErrorCodes errorCodes) {
    super(errorCodes.getErrorMessage());
    this.errorCodes = errorCodes;
  }
}
