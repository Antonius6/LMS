package org.route.lms.auth.model;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
public class LoginAttempt {
    private int failedAttempts = 1;
    private final Instant firstFailedAttemptAt;


    public LoginAttempt(Instant firstFailedAttemptAt) {
        this.firstFailedAttemptAt = firstFailedAttemptAt;
    }
}

