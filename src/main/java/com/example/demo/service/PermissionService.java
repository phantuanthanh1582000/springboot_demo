package com.example.demo.service;

import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import com.example.demo.dto.req.PermissionRequest;
import com.example.demo.dto.res.PermissionResponse;
import com.example.demo.entity.Permission;
import com.example.demo.exception.ErrorCode;
import com.example.demo.exception.MyAppException;
import com.example.demo.mapper.PermissionMapper;
import com.example.demo.repository.PermissionRepository;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class PermissionService {
    PermissionRepository permissionRepository;
    PermissionMapper permissionMapper;

    @PreAuthorize("hasRole('ADMIN')")
    public PermissionResponse createPermission (PermissionRequest req){
        if(permissionRepository.existsById(req.getName())){
            throw new MyAppException(ErrorCode.EXISTED);
        }
        Permission permission = permissionMapper.toPermission(req);
        permission = permissionRepository.save(permission);
        PermissionResponse permissionResponse = permissionMapper.tPermissionResponse(permission);
        return permissionResponse;
    }

    @PreAuthorize("hasRole('ADMIN')")
    public List<PermissionResponse> getAllPermissions(){
        List<Permission> lPermissions = permissionRepository.findAll();
        return permissionMapper.tList(lPermissions); 
    }

    @PreAuthorize("hasRole('ADMIN')")
    public PermissionResponse updatePermission(String permissionName, PermissionRequest permissionRequest){
        Permission permission = permissionRepository.findById(permissionName).orElseThrow(()->new MyAppException(ErrorCode.NOT_FOUND));
        permission.setDescription(permissionRequest.getDescription());
        Permission updatedPermission = permissionRepository.save(permission);
        return permissionMapper.tPermissionResponse(updatedPermission);
    }

    @PreAuthorize("hasRole('ADMIN')")
    public void deletePermission(String permissionName){
        permissionRepository.findById(permissionName).orElseThrow(()-> new MyAppException(ErrorCode.NOT_FOUND));
        permissionRepository.deleteById(permissionName);
    }
}
