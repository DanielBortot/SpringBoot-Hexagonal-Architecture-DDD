package com.hexagonal.template.spring_hexagonal_template.common.domain.events;

import java.util.Date;

public abstract class DomainEventRoot {

    private Date occurredOn;
    private String eventName;

    protected DomainEventRoot() {
        this.occurredOn = new Date();
        this.eventName = getClass().getSimpleName();
    }

    public Date getOccurredOn() {
        return occurredOn;
    }

    public String getEventName() {
        return eventName;
    }

}
