package com.hexagonal.template.spring_hexagonal_template.common.infrastructure.timers;

import org.springframework.stereotype.Component;

import com.hexagonal.template.spring_hexagonal_template.common.application.timers.ITimer;

@Component("timerTimestamp")
public class TimerTimestamp implements ITimer {

    @Override
    public Long getTime() {
        return System.currentTimeMillis();
    }
    
}
