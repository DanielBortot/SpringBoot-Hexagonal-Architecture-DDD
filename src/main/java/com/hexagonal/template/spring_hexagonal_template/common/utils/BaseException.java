package com.hexagonal.template.spring_hexagonal_template.common.utils;

import java.io.PrintWriter;
import java.io.StringWriter;

public abstract class BaseException extends Throwable {
    private BaseExceptionEnum type;

    public BaseException(String message) {
        super(message);
        type = BaseExceptionEnum.NOT_REGISTERED;
    }

    public BaseException(String message, BaseExceptionEnum type) {
        super(message);
        this.type = type;
    }

    public BaseException(String message, Throwable cause) {
        super(message, cause);
        type = BaseExceptionEnum.NOT_REGISTERED;
    }

    public BaseException(String message, Throwable cause, BaseExceptionEnum type) {
        super(message, cause);
        this.type = type;
    }

    public BaseExceptionEnum getType() {
        return type;
    }

    public String getStackTraceAsString() {
        StringWriter sw = new StringWriter();
        PrintWriter pw = new PrintWriter(sw);
        this.printStackTrace(pw);
        return sw.toString();
    }
}
