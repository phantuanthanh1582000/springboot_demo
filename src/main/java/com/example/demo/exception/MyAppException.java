package com.example.demo.exception;

public class MyAppException extends RuntimeException {
    private ErrorCode errorCode;

    public MyAppException(ErrorCode errorCode){
        super(errorCode.getMess());
        this.errorCode = errorCode;
    }

    public ErrorCode getErrorCode(){
        return errorCode;
    }

    public void setErrorCode(ErrorCode errorCode){
        this.errorCode = errorCode;
    }
}
