package com.hexagonal.template.spring_hexagonal_template.common.domain.exceptions;

import com.hexagonal.template.spring_hexagonal_template.common.utils.BaseException;
import com.hexagonal.template.spring_hexagonal_template.common.utils.BaseExceptionEnum;

public class DomainException extends BaseException {

    public DomainException(String message) {
        super(message, BaseExceptionEnum.DOMAIN_EXCEPTION);
    }

    public DomainException(String message, Throwable cause) {
        super(message, cause, BaseExceptionEnum.DOMAIN_EXCEPTION);
    }

}
