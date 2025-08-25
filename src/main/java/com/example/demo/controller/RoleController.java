package com.example.demo.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.req.RoleResquest;
import com.example.demo.dto.res.BaseResponse;
import com.example.demo.dto.res.RoleResponse;
import com.example.demo.service.RoleService;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;




@RestController
@RequestMapping("/roles")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class RoleController {
    RoleService roleService;

    @PostMapping
    public BaseResponse<RoleResponse> createRoleController(@RequestBody RoleResquest req) {
        RoleResponse roleResponse = roleService.createRole(req);
        
        return BaseResponse.<RoleResponse>builder().code(1).mess("Tạo role thành công").data(roleResponse).build();
    }

    @GetMapping
    public BaseResponse<List<RoleResponse>>getAllRolesController() {
        List<RoleResponse> list = roleService.getAllRoles();
        return BaseResponse.<List<RoleResponse>>builder().code(1).mess("Lấy tất cả roles thành công").data(list).build();
    }
    
    @DeleteMapping("/{roleName}")
    public BaseResponse<Void> deleteRoleController(@PathVariable String roleName){
        roleService.deleteRole(roleName);
        return BaseResponse.<Void>builder().code(1).mess("Xóa role thành công").data(null).build();
    }

    @PutMapping("/{roleName}")
    public BaseResponse<RoleResponse> updateRoleController(@PathVariable String roleName, @RequestBody RoleResquest req) {
        RoleResponse response = roleService.updateRole(roleName, req);
        
        return BaseResponse.<RoleResponse>builder().code(1).mess("Cập nhật role thành công").data(response).build();
    }
}
