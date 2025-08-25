package com.example.demo.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import com.example.demo.dto.req.RoleResquest;
import com.example.demo.dto.res.RoleResponse;
import com.example.demo.entity.Role;

@Mapper(
    componentModel = "spring",
    nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface RoleMapper {
    @Mapping(target = "permissions", ignore = true)
    Role tRole(RoleResquest roleResquest);
    
    RoleResponse tRoleResponse(Role role);

    List<RoleResponse> tList(List<Role> lRoles);

    @Mapping(target = "name", ignore = true)
    @Mapping(target = "permissions", ignore = true)
    void updateRole(RoleResquest req, @MappingTarget Role role);
}
