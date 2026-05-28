package com.miaoqichao.common.exception;

import com.miaoqichao.common.api.ResultCode;
import lombok.Getter;

/**
 * Custom Business Exception
 */
@Getter
public class BusinessException extends RuntimeException {
    private final long code;
    private final String message;

    public BusinessException(String message) {
        super(message);
        this.code = ResultCode.FAILED.getCode();
        this.message = message;
    }

    public BusinessException(ResultCode resultCode) {
        super(resultCode.getMessage());
        this.code = resultCode.getCode();
        this.message = resultCode.getMessage();
    }
}
