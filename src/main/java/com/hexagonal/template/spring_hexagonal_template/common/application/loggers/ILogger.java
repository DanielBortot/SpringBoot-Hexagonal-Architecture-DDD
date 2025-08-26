package com.hexagonal.template.spring_hexagonal_template.common.application.loggers;

public interface ILogger {
    public void successLog(String serviceName, String message, String input, String time);
    public void errorLog(String serviceName, String message, String input, String time, Throwable cause);
}