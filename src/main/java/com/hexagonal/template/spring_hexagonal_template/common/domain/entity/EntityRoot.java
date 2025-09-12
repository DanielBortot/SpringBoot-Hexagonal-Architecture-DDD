package com.hexagonal.template.spring_hexagonal_template.common.domain.entity;

import com.hexagonal.template.spring_hexagonal_template.common.domain.value_object.ValueObjectRoot;

public class EntityRoot<T extends ValueObjectRoot<T> > {
    
    protected T id;

    protected EntityRoot(T id) {
        this.id = id;
    }

    public T getIdVO() {
        return id;
    }
    
}
