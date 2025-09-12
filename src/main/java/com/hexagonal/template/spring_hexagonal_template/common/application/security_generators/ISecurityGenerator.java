package com.hexagonal.template.spring_hexagonal_template.common.application.security_generators;

import com.hexagonal.template.spring_hexagonal_template.common.utils.Result;

public interface ISecurityGenerator<T> {
    public Result<T> extractUserData(String token);
    public Result<Boolean> isTokenExpired(String token);
}
