package com.hexagonal.template.spring_hexagonal_template.common.application.aspects.exception_decorators;

import com.hexagonal.template.spring_hexagonal_template.common.application.services.IService;
import com.hexagonal.template.spring_hexagonal_template.common.application.services.decorators.BaseDecorator;
import com.hexagonal.template.spring_hexagonal_template.common.utils.BaseException;
import com.hexagonal.template.spring_hexagonal_template.common.utils.Result;

public class ExceptionDecorator<I, O> extends BaseDecorator<I, O> {

    public ExceptionDecorator(IService<I, O> wrappee) {
        super(wrappee);
    }

    @Override
    public Result<O> execute(I input) throws BaseException {
        Result<O> value = wrappee.execute(input);

        if (value.isError()) {
            throw value.getError();
        }

        return value;
    }

}
