package com.hexagonal.template.spring_hexagonal_template.common.infrastructure.exceptions;

import com.hexagonal.template.spring_hexagonal_template.common.infrastructure.exceptions.enums.InfrastructureExceptionEnum;
import com.hexagonal.template.spring_hexagonal_template.common.utils.BaseException;
import com.hexagonal.template.spring_hexagonal_template.common.utils.BaseExceptionEnum;

public class InfrastructureException extends BaseException {

    private InfrastructureExceptionEnum infraType = InfrastructureExceptionEnum.INTERNAL_SERVER_ERROR;

    public InfrastructureException(String message) {
        super(message, BaseExceptionEnum.INFRAESTRUCTURE_EXCEPTION);
    }

    public InfrastructureException(String message, InfrastructureExceptionEnum infraType) {
        super(message, BaseExceptionEnum.INFRAESTRUCTURE_EXCEPTION);
        this.infraType = infraType;
    }

    public InfrastructureException(String message, Throwable cause) {
        super(message, cause, BaseExceptionEnum.INFRAESTRUCTURE_EXCEPTION);
    }

    public InfrastructureException(String message, Throwable cause, InfrastructureExceptionEnum infraType) {
        super(message, cause, BaseExceptionEnum.INFRAESTRUCTURE_EXCEPTION);
        this.infraType = infraType;
    }

    public InfrastructureExceptionEnum getInfraType() {
        return infraType;
    }
}
