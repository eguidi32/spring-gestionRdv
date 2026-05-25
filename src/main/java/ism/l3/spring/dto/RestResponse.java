package ism.l3.spring.dto;

import java.time.LocalDateTime;

public record RestResponse<T>(
    boolean success,
    int status,
    String message,
    T data,
    LocalDateTime timestamp
) {
    public static <T> RestResponse<T> success(int status, String message, T data) {
        return new RestResponse<>(true, status, message, data, LocalDateTime.now());
    }

    public static <T> RestResponse<T> error(int status, String message, T data) {
        return new RestResponse<>(false, status, message, data, LocalDateTime.now());
    }
}
