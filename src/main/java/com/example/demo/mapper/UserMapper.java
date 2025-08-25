package com.example.demo.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import com.example.demo.dto.req.UserCreateRequest;
import com.example.demo.dto.req.UserUpdateRequest;
import com.example.demo.dto.res.UserResponse;
import com.example.demo.entity.User;

@Mapper(
    componentModel = "spring",
    nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface UserMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "roles", ignore = true)
    User toUser(UserCreateRequest req);

    UserResponse tUserResponse(User user);

    List<UserResponse> tList(List<User> list);

    @Mapping(target = "roles", ignore = true)
    public void updateUser(UserUpdateRequest req, @MappingTarget User user);
}
