package com.example.demo.mapper;

import java.util.List;

import org.mapstruct.Mapper;

import com.example.demo.dto.req.PermissionRequest;
import com.example.demo.dto.res.PermissionResponse;
import com.example.demo.entity.Permission;

@Mapper(componentModel = "spring")
public interface PermissionMapper {
    Permission toPermission(PermissionRequest req);
    PermissionResponse tPermissionResponse(Permission permission);
    List<PermissionResponse> tList(List<Permission> pList);
}
