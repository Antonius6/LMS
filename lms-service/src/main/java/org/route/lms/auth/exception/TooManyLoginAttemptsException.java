package org.route.lms.auth.exception;

import org.route.lms.common.exception.ApiException;
import org.springframework.http.HttpStatus;

public class TooManyLoginAttemptsException extends ApiException {
    public TooManyLoginAttemptsException(String message) {
        super(message, HttpStatus.TOO_MANY_REQUESTS,"429 TOO_MANY_REQUESTS");
    }
}
