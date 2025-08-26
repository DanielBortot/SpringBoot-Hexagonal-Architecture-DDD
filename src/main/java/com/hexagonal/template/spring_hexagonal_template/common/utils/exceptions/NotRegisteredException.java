package com.hexagonal.template.spring_hexagonal_template.common.utils.exceptions;

import com.hexagonal.template.spring_hexagonal_template.common.utils.BaseException;
import com.hexagonal.template.spring_hexagonal_template.common.utils.BaseExceptionEnum;

public class NotRegisteredException extends BaseException {

    public NotRegisteredException(String message) {
        super(message, BaseExceptionEnum.NOT_REGISTERED);
    }

    public NotRegisteredException(String message, Throwable cause) {
        super(message, cause, BaseExceptionEnum.NOT_REGISTERED);
    }
}