package org.route.lms.user.mapper;

import javax.annotation.processing.Generated;
import org.route.lms.auth.dto.RegisterRequest;
import org.route.lms.user.dto.UserResponse;
import org.route.lms.user.entity.User;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-12-27T18:04:47+0200",
    comments = "version: 1.6.3, compiler: javac, environment: Java 26 (Oracle Corporation)"
)
@Component
public class UserMapperImpl implements UserMapper {

    @Override
    public UserResponse toUserResponse(User user) {
        if ( user == null ) {
            return null;
        }

        UserResponse.UserResponseBuilder userResponse = UserResponse.builder();

        userResponse.id( user.getId() );
        userResponse.fullName( user.getFullName() );
        userResponse.email( user.getEmail() );
        userResponse.phone( user.getPhone() );
        userResponse.role( user.getRole() );

        return userResponse.build();
    }

    @Override
    public User toUser(RegisterRequest registerRequest) {
        if ( registerRequest == null ) {
            return null;
        }

        User.UserBuilder user = User.builder();

        user.fullName( registerRequest.getFullName() );
        user.email( registerRequest.getEmail() );
        user.phone( registerRequest.getPhone() );

        return user.build();
    }
}
