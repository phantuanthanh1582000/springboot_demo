package com.example.demo.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;

import lombok.Getter;

@Getter
public enum ErrorCode {
    
    EXISTED(1001, "Thông tin đã tồn tại", HttpStatus.CONFLICT),
    NOT_FOUND(1002, "Thông tin không tồn tại", HttpStatus.NOT_FOUND),

    ACCESS_DENIED(1005, "Truy cập bị từ chối", HttpStatus.FORBIDDEN),
    DATABASE_ERROR(1006, "Lỗi cơ sở dữ liệu", HttpStatus.INTERNAL_SERVER_ERROR),
    WRONG_PASSWORD(1007, "Sai mật khẩu", HttpStatus.UNAUTHORIZED),
    TOKEN_EXPIRED(1008, "Token đã hết hạn, vui lòng đăng nhập lại", HttpStatus.UNAUTHORIZED),
    TOKEN_INVALID(1009, "Token không hợp lệ", HttpStatus.UNAUTHORIZED),

    KEY_INVALID(2000, "Key không đúng", HttpStatus.BAD_REQUEST),
    USERNAME_EMPTY(2001, "Username không được để trống", HttpStatus.BAD_REQUEST),
    USERNAME_SHORT(2002, "Username phải có ít nhất 6 ký tự", HttpStatus.BAD_REQUEST),
    PASSWORD_EMPTY(2003, "Password không được để trống", HttpStatus.BAD_REQUEST),
    PASSWORD_SHORT(2004, "Password phải có ít nhất 8 ký tự", HttpStatus.BAD_REQUEST),
    FIRSTNAME_EMPTY(2005, "Firstname không được để trống", HttpStatus.BAD_REQUEST),
    LASTNAME_EMPTY(2006, "Lastname không được để trống", HttpStatus.BAD_REQUEST),
    DAYOFBIRTH_NULL(2007, "Ngày sinh không được để trống", HttpStatus.BAD_REQUEST),
    DAYOFBIRTH_INVALID(2008, "Ngày sinh không hợp lệ (phải là ngày trong quá khứ)", HttpStatus.BAD_REQUEST),

    INTERNAL_SERVER_ERROR(0, "Lỗi hệ thống, vui lòng thử lại sau", HttpStatus.INTERNAL_SERVER_ERROR);

    
    private int code;
    private String mess;
    private HttpStatusCode httpStatusCode;

    ErrorCode(int code, String mess, HttpStatusCode httpStatusCode) {
        this.code = code;
        this.mess = mess;
        this.httpStatusCode = httpStatusCode;
    }
}
