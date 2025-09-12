package com.hexagonal.template.spring_hexagonal_template.common.application.aspects.logger_decorators;

import com.hexagonal.template.spring_hexagonal_template.common.application.loggers.ILogger;
import com.hexagonal.template.spring_hexagonal_template.common.application.services.IService;
import com.hexagonal.template.spring_hexagonal_template.common.application.services.decorators.BaseDecorator;
import com.hexagonal.template.spring_hexagonal_template.common.application.timers.ITimer;
import com.hexagonal.template.spring_hexagonal_template.common.utils.BaseException;
import com.hexagonal.template.spring_hexagonal_template.common.utils.Result;

public class LoggerDecorator<I, O> extends BaseDecorator<I, O> {

    private ILogger logger;
    private ITimer timer;

    public LoggerDecorator(IService<I, O> wrappee, ILogger logger, ITimer timer) {
        super(wrappee);
        this.logger = logger;
        this.timer = timer;
    }

    @Override
    public Result<O> execute(I input) throws BaseException {

        Long beginingTime = timer.getTime();
        Result<O> data = wrappee.execute(input);
        Long endingTime = timer.getTime();
        Long time = endingTime - beginingTime;
        
        if (data.isError()) {
            logger.errorLog(
                wrappee.getClass().getSimpleName(), 
                "Error execute: Error: " + data.getError().getCause() + " -- ", 
                input.toString(),
                time.toString(),
                (data.getError().getCause() != null) ? data.getError().getCause() : null
            );
        } else {
            logger.successLog(
                wrappee.getClass().getSimpleName(), 
                "Successful execute: -- ", 
                input.toString(),
                time.toString()
            );
        }

        return data;
    }
    
}
