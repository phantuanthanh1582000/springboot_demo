package com.example.demo.controller;

import org.springframework.web.bind.annotation.RestController;
import com.example.demo.dto.req.IntrospectRequest;
import com.example.demo.dto.req.LoginRequest;
import com.example.demo.dto.req.LogoutRequest;
import com.example.demo.dto.res.BaseResponse;
import com.example.demo.dto.res.IntrospectResponse;
import com.example.demo.dto.res.LoginResponse;
import com.example.demo.service.AuthService;
import com.nimbusds.jose.JOSEException;

import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.text.ParseException;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class AuthController {

    AuthService authService;

    @PostMapping("/login")
    public BaseResponse<LoginResponse> loginController (@RequestBody @Valid LoginRequest req){
        LoginResponse loginResponse = authService.login(req);
        return BaseResponse.<LoginResponse>builder()
                .code(1)
                .mess("Đăng nhập thành công")
                .data(loginResponse)
                .build();
    }

    @PostMapping("/logout")
    public BaseResponse<Void> logoutController(@RequestBody LogoutRequest req) throws ParseException, JOSEException {
        authService.logout(req);
        return BaseResponse.<Void>builder()
                .code(1)
                .mess("Đăng xuất thành công")
                .data(null)
                .build();
    }

    @PostMapping("/introspect")
    public BaseResponse<IntrospectResponse> introSpectController(@RequestBody IntrospectRequest req) throws ParseException, JOSEException {
        IntrospectResponse valid = authService.introSpect(req);
        return BaseResponse.<IntrospectResponse>builder()
                .code(1)
                .mess("Thành công")
                .data(valid)
                .build();
    }
}
