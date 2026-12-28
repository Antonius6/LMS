package org.route.lms.user.service;

import lombok.NonNull;
import org.route.lms.common.security.CustomerUserDetails;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.transaction.annotation.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.route.lms.auth.dto.RegisterRequest;
import org.route.lms.user.dto.UserResponse;
import org.route.lms.user.entity.User;
import org.route.lms.user.enums.Role;
import org.route.lms.user.exception.UserException;
import org.route.lms.user.mapper.UserMapper;
import org.route.lms.user.repository.UserRepo;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
@Slf4j
public class UserService implements UserDetailsService {

    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;

    public UserService(UserRepo userRepo, PasswordEncoder passwordEncoder, UserMapper userMapper) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
        this.userMapper = userMapper;
    }


    @Transactional
    public UserResponse register(RegisterRequest request) {
        String email = request.getEmail().trim().toLowerCase();

        if(userRepo.existsByEmail(email)){
            log.warn("registration rejected , email : {} is already used" , email);
            throw new UserException("email already exists", HttpStatus.CONFLICT, "EMAIL_ALREADY_EXISTS");

        }

        User user =  User.builder()
                .fullName(request.getFullName().trim())
                .password(passwordEncoder.encode(request.getPassword()))
                .email(email)
                .phone(request.getPhone())
                .role(Role.STUDENT)
                .build();

        userRepo.save(user);
        return userMapper.toUserResponse(user);

    }



    @Override
    public UserDetails loadUserByUsername(@NonNull String email) throws UsernameNotFoundException {

       User user = userRepo.findByEmail(email)
               .orElseThrow(() -> {
                   log.debug("user not found with email : {}", email);
                   return new UsernameNotFoundException("user not found with email : " + email);
               });


       return new  CustomerUserDetails(user);


    }
}
