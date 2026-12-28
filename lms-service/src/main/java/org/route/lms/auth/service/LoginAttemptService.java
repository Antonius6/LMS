package org.route.lms.auth.service;

import org.route.lms.auth.model.LoginAttempt;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.concurrent.ConcurrentHashMap;

@Service

public class LoginAttemptService {

    private static final long ATTEMPT_WINDOW_SECONDS = 900;

    private final ConcurrentHashMap<String, LoginAttempt> failedAttempts = new ConcurrentHashMap<>();

    public void recordFailedAttempt(String email) {
        failedAttempts.compute(email, (key, attempt) -> {
            Instant now = Instant.now();

            if (attempt == null
                    || !now.isBefore(attempt.getFirstFailedAttemptAt().plusSeconds(ATTEMPT_WINDOW_SECONDS))) {
                return new LoginAttempt(now);
            }

            attempt.setFailedAttempts(attempt.getFailedAttempts() + 1);
            return attempt;
        });
    }


    public boolean isBlocked(String email) {

        LoginAttempt attempt = failedAttempts.get(email);

        if (attempt == null) {
            return false;
        }

        return attempt.getFailedAttempts() >= 5
                && Instant.now().isBefore(
                attempt.getFirstFailedAttemptAt()
                        .plusSeconds(ATTEMPT_WINDOW_SECONDS)
        );
    }

    public void resetAttempts(String email) {
        failedAttempts.remove(email);
    }

}