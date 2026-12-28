package org.route.lms.user.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.route.lms.auth.dto.RegisterRequest;
import org.route.lms.user.dto.UserResponse;
import org.route.lms.user.entity.User;

@Mapper(componentModel = "spring")
public interface UserMapper {


    UserResponse toUserResponse(User user);

    @Mapping(target = "password", ignore = true)
    @Mapping(target = "role" , ignore = true)
    User toUser(RegisterRequest registerRequest);

}
