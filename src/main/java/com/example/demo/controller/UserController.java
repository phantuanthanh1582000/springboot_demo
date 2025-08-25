package com.example.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.req.UserCreateRequest;
import com.example.demo.dto.req.UserUpdateRequest;
import com.example.demo.dto.res.BaseResponse;
import com.example.demo.dto.res.UserResponse;
import com.example.demo.service.UserService;

import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;


import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;



@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class UserController {
    
    UserService userService;

    @PostMapping
    public BaseResponse<UserResponse> createUserController(@RequestBody @Valid UserCreateRequest req) {
        UserResponse createUser = userService.createUser(req);
        return BaseResponse.<UserResponse>builder().code(1).mess("Tạo người dùng thành công").data(createUser).build();
    }

    @GetMapping
    public BaseResponse<List<UserResponse>> getAllUsersController() {
        List<UserResponse> allusers = userService.getAllUsers();
        return BaseResponse.<List<UserResponse>>builder().code(1).mess("Lấy tất cả user thành công").data(allusers).build(); 
    }
    
    @GetMapping("/{userId}")
    public BaseResponse<UserResponse> getUserByIdController(@PathVariable String userId) {
        UserResponse user = userService.getUserById(userId);
        return BaseResponse.<UserResponse>builder().code(1).mess("Lấy user theo ID thành công").data(user).build();
    }

    @PutMapping("/update")
    public BaseResponse<UserResponse> updateUserController(@RequestBody @Valid UserUpdateRequest req) {
        UserResponse user = userService.updateUser(req);
        
        return BaseResponse.<UserResponse>builder().code(1).mess("Cập nhật user thành công").data(user).build();
    }

    @GetMapping("/myinfo")
    public BaseResponse<UserResponse> getMyInfoController() {
        UserResponse response = userService.getMyInfo();
        return BaseResponse.<UserResponse>builder().code(1).mess("Lấy thông tin cá nhân thành công").data(response).build();
    }
    

    @DeleteMapping("/{userId}")
    public BaseResponse<Void> deleteUserController(@PathVariable String userId){
        userService.deleteUser(userId);
        return BaseResponse.<Void>builder().code(1).mess("Xóa người dùng thành công").data(null).build();
    }
}
