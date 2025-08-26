package com.hexagonal.template.spring_hexagonal_template.common.domain.value_object;

public abstract class ValueObjectRoot<T> {
    abstract boolean valueEquals(T value);
}
