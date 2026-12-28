package org.route.lms.user.exception;

import org.route.lms.common.exception.ApiException;
import org.springframework.http.HttpStatus;

public class UserException extends ApiException {

    public UserException(String message, HttpStatus status,String code) {
        super(message,status, code);
    }
}
