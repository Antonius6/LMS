package org.route.lms.auth.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.route.lms.auth.dto.LoginRequest;
import org.route.lms.auth.dto.LoginResponse;
import org.route.lms.auth.dto.RegisterRequest;
import org.route.lms.auth.exception.TooManyLoginAttemptsException;
import org.route.lms.common.security.JwtService;
import org.route.lms.user.dto.UserResponse;
import org.route.lms.user.service.UserService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthService {

    private static final String TOKEN_TYPE = "Bearer";
    private final AuthenticationManager authenticationManager;
    private final UserService userService;
    private final JwtService jwtService;
    private final LoginAttemptService loginAttemptService;

    public UserResponse register (RegisterRequest request){
        return userService.register(request);
    }


    public LoginResponse login (LoginRequest request){


        String email = request.getEmail().trim().toLowerCase();

        if(loginAttemptService.isBlocked(email)){
            log.warn("To Many Requests with email {}",email);
            throw new TooManyLoginAttemptsException("To Many Requests");
        }

        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(email, request.getPassword())
            );
            UserDetails userDetails = (UserDetails) authentication.getPrincipal();
            loginAttemptService.resetAttempts(email);
            return toLoginResponse(userDetails);

        }
        catch (BadCredentialsException e) {
            loginAttemptService.recordFailedAttempt(email);
            throw new BadCredentialsException("Invalid email or password");

        }

    }


    private LoginResponse toLoginResponse ( UserDetails userDetails){

        return new LoginResponse(jwtService.generateToken(userDetails),TOKEN_TYPE,jwtService.getExpirationSeconds());
    }

}
