package com.vksviit.spring.bookself.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ApiResponse<T> {
    private boolean success;
    private String message;
    private T data;
    private int status; // HTTP status code

    // Static factory methods for convenience
    public static <T> ApiResponse<T> success(T data, String message, HttpStatus httpStatus) {
        return new ApiResponse<>(true, message, data, httpStatus.value());
    }

    public static <T> ApiResponse<T> success(T data, HttpStatus httpStatus) {
        return new ApiResponse<>(true, "Operation successful", data, httpStatus.value());
    }

    public static <T> ApiResponse<T> error(String message, HttpStatus httpStatus) {
        return new ApiResponse<>(false, message, null, httpStatus.value());
    }

    public static <T> ApiResponse<T> error(String message, T data, HttpStatus httpStatus) {
        return new ApiResponse<>(false, message, data, httpStatus.value());
    }
}