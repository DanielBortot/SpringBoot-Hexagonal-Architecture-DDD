package com.hexagonal.template.spring_hexagonal_template.common.application.services.decorators;

import com.hexagonal.template.spring_hexagonal_template.common.application.services.IService;
import com.hexagonal.template.spring_hexagonal_template.common.utils.BaseException;
import com.hexagonal.template.spring_hexagonal_template.common.utils.Result;

public abstract class BaseDecorator<I, O> implements IService<I, O> {
    
    protected IService<I, O> wrappee;

    public BaseDecorator(IService<I, O> wrappee) {
        this.wrappee = wrappee;
    }

    public abstract Result<O> execute(I input) throws BaseException;
}
