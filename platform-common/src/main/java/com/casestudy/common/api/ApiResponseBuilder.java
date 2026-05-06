package com.casestudy.common.api;

import org.springframework.http.HttpStatus;

public final class ApiResponseBuilder {

    private ApiResponseBuilder() {
    }

    public static <T> ApiResponse<T> success(final HttpStatus status, final String message, final T data) {
        return new ApiResponse<>(status.value(), message, data);
    }

    public static ApiResponse<Void> success(final HttpStatus status, final String message) {
        return new ApiResponse<>(status.value(), message, null);
    }
}
