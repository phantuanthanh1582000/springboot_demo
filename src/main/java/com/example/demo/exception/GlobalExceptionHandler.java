package com.example.demo.exception;

import org.springframework.security.access.AccessDeniedException;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.example.demo.dto.res.BaseResponse;

@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(value = MyAppException.class)
    ResponseEntity<BaseResponse<Void>> handlingMyAppException(MyAppException exception){

        BaseResponse<Void> response = new BaseResponse<>(exception.getErrorCode().getCode(), exception.getMessage(), null);

        return ResponseEntity.status(exception.getErrorCode().getHttpStatusCode()).body(response);
    }

    @ExceptionHandler(value = MethodArgumentNotValidException.class)
    ResponseEntity<BaseResponse<Void>> handlingMethodArgumentNotValidException(MethodArgumentNotValidException exception){

        String enumKey = exception.getFieldError().getDefaultMessage();

        ErrorCode errorCode;

        try {
            errorCode = ErrorCode.valueOf(enumKey);
        } catch (IllegalArgumentException e) {
            errorCode = ErrorCode.KEY_INVALID;
        }

        BaseResponse<Void> response = new BaseResponse<>(errorCode.getCode(), errorCode.getMess(), null);
        return ResponseEntity.status(errorCode.getHttpStatusCode()).body(response);
    }

    @ExceptionHandler(value = AccessDeniedException.class) 
    ResponseEntity<BaseResponse<Void>> handlingAccessDeniedException(AccessDeniedException exception){
        ErrorCode errorCode = ErrorCode.ACCESS_DENIED;
        return ResponseEntity
            .status(errorCode.getHttpStatusCode())
            .body(BaseResponse.<Void>builder().code(errorCode.getCode()).mess(errorCode.getMess()).data(null).build());
    }

    @ExceptionHandler(value = Exception.class)
    ResponseEntity<BaseResponse<Void>> handlingException(Exception exception){
        return ResponseEntity
            .status(ErrorCode.INTERNAL_SERVER_ERROR.getHttpStatusCode())
            .body(BaseResponse.<Void>builder().code(ErrorCode.INTERNAL_SERVER_ERROR.getCode()).mess(ErrorCode.INTERNAL_SERVER_ERROR.getMess()).data(null).build());
    }
}
