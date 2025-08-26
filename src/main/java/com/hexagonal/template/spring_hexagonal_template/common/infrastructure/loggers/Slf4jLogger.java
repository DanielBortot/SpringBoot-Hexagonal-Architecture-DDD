package com.hexagonal.template.spring_hexagonal_template.common.infrastructure.loggers;

import java.io.PrintWriter;
import java.io.StringWriter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import com.hexagonal.template.spring_hexagonal_template.common.application.loggers.ILogger;

@Component("slf4jLogger")
public class Slf4jLogger implements ILogger {

    private String createStackTrace(Throwable causes) {
        StringWriter sw = new StringWriter();
        PrintWriter pw = new PrintWriter(sw);
        causes.printStackTrace(pw);
        pw.println("\n");
        return sw.toString();
    }

    @Override
    public void successLog(String serviceName, String message, String input, String time) {
        Logger logger = LoggerFactory.getLogger(serviceName);
        logger.info("{} Input: {} Time: {} ms", message, input, time);
    }

    @Override
    public void errorLog(String serviceName, String message, String input, String time, Throwable cause) {
        Logger logger = LoggerFactory.getLogger(serviceName);
        logger.error("{} Input: {} Time: {} ms \n Stack Trace: {}", message, input, time, createStackTrace(cause));
    }
    
}
