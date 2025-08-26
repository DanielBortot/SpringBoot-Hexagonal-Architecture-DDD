package com.hexagonal.template.spring_hexagonal_template.common.utils;

public class Result<T> {
    private T value;
    private BaseException error;

    private Result(T value) {
        this.value = value;
    }

    private Result(BaseException error) {
        this.error = error;
    }

    public static <T> Result<T> success(T value) {
        return new Result<>(value);
    }

    public static <T> Result<T> fail(BaseException error) {
        return new Result<T>(error);
    }

    public T getValue() {
        return value;
    }

    public BaseException getError() {
        return error;
    }

    public boolean isSuccess() {
        return error == null;
    }

    public boolean isError() {
        return error != null;
    }
}
