package com.example.demo.controller;



import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.req.PermissionRequest;
import com.example.demo.dto.res.BaseResponse;
import com.example.demo.dto.res.PermissionResponse;
import com.example.demo.service.PermissionService;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;



@RestController
@RequiredArgsConstructor
@RequestMapping("/permissions")
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class PermissionController {

    PermissionService permissionService;

    @PostMapping
    public BaseResponse<PermissionResponse> createPermissionController(@RequestBody PermissionRequest req) {
        PermissionResponse permissionResponse = permissionService.createPermission(req);
        return BaseResponse.<PermissionResponse>builder().code(1).mess("Tạo permission thành công").data(permissionResponse).build();
    }

    @GetMapping
    public BaseResponse<List<PermissionResponse>> getAllPermissionsController() {
        List<PermissionResponse> lPermissionResponses = permissionService.getAllPermissions();
        return BaseResponse.<List<PermissionResponse>>builder().code(1).mess("Lấy tất cả các permissions thành công").data(lPermissionResponses).build();
    }
    
    @PutMapping("/{permissionName}")
    public BaseResponse<PermissionResponse> updatePermissionController(@PathVariable String permissionName, @RequestBody PermissionRequest permissionRequest) {
        PermissionResponse pResponse = permissionService.updatePermission(permissionName, permissionRequest);
        return BaseResponse.<PermissionResponse>builder().code(1).mess("Cập nhật permission thành công").data(pResponse).build();
    }

    @DeleteMapping("/{permissionName}")
    public BaseResponse<Void> deletePermissionController(@PathVariable String permissionName){
        permissionService.deletePermission(permissionName);
        return BaseResponse.<Void>builder().code(1).mess("Xóa permission thành công").data(null).build();
    }
}
