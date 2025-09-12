package com.hexagonal.template.spring_hexagonal_template.common.application.event_publishers;

public interface IEventPublisher<T> {
    void publish(T event);
}
