package com.example.demo.service;

import java.util.HashSet;
import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import com.example.demo.dto.req.RoleResquest;
import com.example.demo.dto.res.RoleResponse;
import com.example.demo.entity.Permission;
import com.example.demo.entity.Role;
import com.example.demo.exception.ErrorCode;
import com.example.demo.exception.MyAppException;
import com.example.demo.mapper.RoleMapper;
import com.example.demo.repository.PermissionRepository;
import com.example.demo.repository.RoleRepository;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class RoleService {
    RoleRepository roleRepository;
    PermissionRepository permissionRepository;
    RoleMapper roleMapper;

    @PreAuthorize("hasRole('ADMIN')")
    public RoleResponse createRole(RoleResquest roleResquest){
        if(roleRepository.existsById(roleResquest.getName())){
            throw new MyAppException(ErrorCode.EXISTED);
        }
        Role role = roleMapper.tRole(roleResquest);

        List<Permission> permission = permissionRepository.findAllById(roleResquest.getPermissionNames());
        role.setPermissions(new HashSet<>(permission));

        role = roleRepository.save(role);
        return roleMapper.tRoleResponse(role);
    }

    @PreAuthorize("hasRole('ADMIN')")
    public List<RoleResponse> getAllRoles(){
        List<RoleResponse> tList = roleMapper.tList(roleRepository.findAll());
        return tList;
    }

    @PreAuthorize("hasRole('ADMIN')")
    public void deleteRole(String name){
        roleRepository.findById(name).orElseThrow(()->new MyAppException(ErrorCode.NOT_FOUND));
        roleRepository.deleteById(name);
    }

    @PreAuthorize("hasRole('ADMIN')")
    public RoleResponse updateRole(String roleName, RoleResquest req){
        Role role = roleRepository.findById(roleName).orElseThrow(()->new MyAppException(ErrorCode.NOT_FOUND));

        roleMapper.updateRole(req, role);
        
        if(req.getPermissionNames() != null && !req.getPermissionNames().isEmpty()){
            List<Permission> list = permissionRepository.findAllById(req.getPermissionNames());
             if (list.isEmpty()) {
                throw new MyAppException(ErrorCode.NOT_FOUND);
            }
            role.setPermissions(new HashSet<>(list));
        }
        role = roleRepository.save(role);

        return roleMapper.tRoleResponse(role);
    }
}
