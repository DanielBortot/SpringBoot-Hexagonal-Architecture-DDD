package com.hexagonal.template.spring_hexagonal_template.common.domain.aggregate;

import java.util.ArrayList;
import java.util.List;

import com.hexagonal.template.spring_hexagonal_template.common.domain.entity.EntityRoot;
import com.hexagonal.template.spring_hexagonal_template.common.domain.events.DomainEventRoot;
import com.hexagonal.template.spring_hexagonal_template.common.domain.value_object.ValueObjectRoot;
import com.hexagonal.template.spring_hexagonal_template.common.utils.BaseException;

public abstract class AggregateRoot<T extends ValueObjectRoot<T>> extends EntityRoot<T> {

    protected List<DomainEventRoot> events = new ArrayList<>();

    protected abstract void validateState() throws BaseException;

    protected void apply(DomainEventRoot event) throws BaseException {
        validateState();
        events.add(event);
    }

    protected AggregateRoot(T id) {
        super(id);
    }

    public List<DomainEventRoot> pullDomainEvents() {
        List<DomainEventRoot> events = this.events;
        this.events = new ArrayList<>();
        return events;
    }
    
}
