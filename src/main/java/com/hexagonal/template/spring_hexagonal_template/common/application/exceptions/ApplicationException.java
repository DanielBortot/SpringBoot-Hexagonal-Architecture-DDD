package com.hexagonal.template.spring_hexagonal_template.common.application.exceptions;

import com.hexagonal.template.spring_hexagonal_template.common.application.exceptions.enums.ApplicationExceptionEnum;
import com.hexagonal.template.spring_hexagonal_template.common.utils.BaseException;
import com.hexagonal.template.spring_hexagonal_template.common.utils.BaseExceptionEnum;

public class ApplicationException extends BaseException {

    private ApplicationExceptionEnum appType = ApplicationExceptionEnum.APPLICATION_ERROR;

    public ApplicationException(String message) {
        super(message, BaseExceptionEnum.APPLICATION_EXCEPTION);
    }

    public ApplicationException(String message, ApplicationExceptionEnum appType) {
        super(message, BaseExceptionEnum.APPLICATION_EXCEPTION);
        this.appType = appType;
    }

    public ApplicationException(String message, Throwable cause) {
        super(message, cause, BaseExceptionEnum.APPLICATION_EXCEPTION);
    }

    public ApplicationException(String message, Throwable cause, ApplicationExceptionEnum appType) {
        super(message, cause, BaseExceptionEnum.APPLICATION_EXCEPTION);
        this.appType = appType;
    }

    public ApplicationExceptionEnum getAppType() {
        return appType;
    }
    
}
