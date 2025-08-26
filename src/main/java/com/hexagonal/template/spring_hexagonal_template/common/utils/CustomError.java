package com.hexagonal.template.spring_hexagonal_template.common.utils;

import java.util.Date;
import java.util.List;

public class CustomError {
    
    private String message;
    private Integer statusCode;
    private Date timestamp;
    private List<String> errors;

    private CustomError(String message, Integer statusCode, Date timestamp) {
        this.message = message;
        this.statusCode = statusCode;
        this.timestamp = timestamp;
    }

    private CustomError(String message, Integer statusCode, Date timestamp, List<String> errors) {
        this.message = message;
        this.statusCode = statusCode;
        this.timestamp = timestamp;
        this.errors = errors;
    }

    public static CustomError create(String message, Integer statusCode, Date timestamp) {
        return new CustomError(message, statusCode, timestamp);
    }

    public static CustomError create(String message, Integer statusCode, Date timestamp, List<String> errors) {
        return new CustomError(message, statusCode, timestamp, errors);
    }

    public String getMessage() {
        return message;
    }

    public Integer getStatusCode() {
        return statusCode;
    }

    public Date getTimestamp() {
        return timestamp;
    }

    public List<String> getErrors() {
        return errors;
    }

}
