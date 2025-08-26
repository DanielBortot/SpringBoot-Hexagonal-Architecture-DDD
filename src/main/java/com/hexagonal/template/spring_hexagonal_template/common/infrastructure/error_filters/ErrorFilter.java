package com.hexagonal.template.spring_hexagonal_template.common.infrastructure.error_filters;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.hexagonal.template.spring_hexagonal_template.common.application.exceptions.ApplicationException;
import com.hexagonal.template.spring_hexagonal_template.common.application.exceptions.enums.ApplicationExceptionEnum;
import com.hexagonal.template.spring_hexagonal_template.common.domain.exceptions.DomainException;
import com.hexagonal.template.spring_hexagonal_template.common.infrastructure.exceptions.InfrastructureException;
import com.hexagonal.template.spring_hexagonal_template.common.infrastructure.exceptions.enums.InfrastructureExceptionEnum;
import com.hexagonal.template.spring_hexagonal_template.common.utils.CustomError;

@RestControllerAdvice
public class ErrorFilter {
    
    @ExceptionHandler({DomainException.class})
    public ResponseEntity<CustomError> manageDomainException(DomainException ex) {
        CustomError error = CustomError.create(
            ex.getMessage(), 
            HttpStatus.BAD_REQUEST.value(), 
            new Date()
        );

        return ResponseEntity.badRequest().body(error);
    }

    @ExceptionHandler({ApplicationException.class})
    public ResponseEntity<CustomError> manageApplicationException(ApplicationException ex) {

        ApplicationExceptionEnum appType = ex.getAppType();
        Integer status;

        switch (appType) {
            case CONFLICT:
                status = HttpStatus.CONFLICT.value();
                break;
            case BAD_REQUEST:
                status = HttpStatus.BAD_REQUEST.value();
                break;
            case UNAUTHORIZED:
                status = HttpStatus.UNAUTHORIZED.value();
                break;
            default:
                status = HttpStatus.INTERNAL_SERVER_ERROR.value();
                break;
        }

        CustomError error = CustomError.create(
            ex.getMessage(), 
            status, 
            new Date()
        );

        return ResponseEntity.status(status).body(error);
    }

    @ExceptionHandler({InfrastructureException.class})
    public ResponseEntity<CustomError> manageInfrastructureException(InfrastructureException ex) {

        InfrastructureExceptionEnum infraType = ex.getInfraType();
        Integer status;

        switch (infraType) {
            case CONFLICT:
                status = HttpStatus.CONFLICT.value();
                break;
            case BAD_REQUEST:
                status = HttpStatus.BAD_REQUEST.value();
                break;
            case UNAUTHORIZED:
                status = HttpStatus.UNAUTHORIZED.value();
                break;
            case NOT_FOUND:
                status = HttpStatus.NOT_FOUND.value();
                break;
            case FORBIDDEN:
                status = HttpStatus.FORBIDDEN.value();
                break;
            default:
                status = HttpStatus.INTERNAL_SERVER_ERROR.value();
                break;
        }

        CustomError error = CustomError.create(
            ex.getMessage(), 
            status, 
            new Date()
        );

        return ResponseEntity.status(status).body(error);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<CustomError> handleValidationExceptions(MethodArgumentNotValidException ex) {
        
        List<String> errors = ex.getBindingResult()
            .getFieldErrors()
            .stream()
            .map(x -> x.getDefaultMessage())
            .collect(Collectors.toList());

        CustomError error = CustomError.create(
            "Error Argumento no valido",
            HttpStatus.BAD_REQUEST.value(),
            new Date(),
            errors
        );

        return ResponseEntity.badRequest().body(error);
    }
}
