package org.route.lms.common.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;
@Getter
public class ApiException extends RuntimeException {
    private final String code;
    private final HttpStatus status;
    public ApiException(String message, HttpStatus status,String code) {
        super(message);
        this.code = code;
        this.status = status;
    }
}
