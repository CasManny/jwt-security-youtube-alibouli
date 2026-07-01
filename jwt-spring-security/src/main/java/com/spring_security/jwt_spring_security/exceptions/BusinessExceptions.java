package com.spring_security.jwt_spring_security.exceptions;


import lombok.Getter;

@Getter
public class BusinessExceptions extends RuntimeException{
    private final ErrorCode errorCode;
    private final Object[] args;

    public BusinessExceptions(final ErrorCode errorCode, final Object... args) {
        super(getFormattedMessage(errorCode, args));
        this.errorCode = errorCode;
        this.args = args;


    }

    private static String getFormattedMessage(ErrorCode errorCode, Object[] args) {
        if(args != null && args.length > 0) {
            return String.format(errorCode.getDefaultMessage(), args);
        }
        return errorCode.getDefaultMessage();
    }
}
