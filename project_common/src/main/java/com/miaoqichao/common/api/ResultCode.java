package com.miaoqichao.common.api;

import lombok.Getter;

/**
 * Common API Result Code
 */
@Getter
public enum ResultCode {
    SUCCESS(200, "Success"),
    FAILED(500, "Internal Server Error"),
    VALIDATE_FAILED(400, "Bad Request"),
    UNAUTHORIZED(401, "Unauthorized"),
    FORBIDDEN(403, "Forbidden");

    private final long code;
    private final String message;

    ResultCode(long code, String message) {
        this.code = code;
        this.message = message;
    }
}
