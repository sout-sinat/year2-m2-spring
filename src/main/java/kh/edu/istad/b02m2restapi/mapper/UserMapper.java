package kh.edu.istad.b02m2restapi.mapper;

import kh.edu.istad.b02m2restapi.dio.UserResponse;
import kh.edu.istad.b02m2restapi.dio.UserCreateRequest;
import kh.edu.istad.b02m2restapi.model.User;
import org.mapstruct.Mapper;

    @Mapper(componentModel = "spring")
    public interface UserMapper {
        //    what is source?
        //  what is target?
        UserResponse mapUserToUserResponse(User user);

        User mapUserCreateRequestToUser(UserCreateRequest userCreateRequest);

    }
