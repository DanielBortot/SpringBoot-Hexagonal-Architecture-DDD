package com.hexagonal.template.spring_hexagonal_template.common.application.services;

import com.hexagonal.template.spring_hexagonal_template.common.utils.BaseException;
import com.hexagonal.template.spring_hexagonal_template.common.utils.Result;

public interface IService<I, O> {
    public Result<O> execute(I input) throws BaseException;
}
