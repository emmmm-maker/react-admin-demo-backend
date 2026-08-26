package com.example.admin.common;

import java.time.LocalDateTime;
import java.util.Map;

public record ApiError(
        String code,
        String message,
        Map<String, String> details,
        LocalDateTime timestamp
) {
    public static ApiError of(String code, String message) {
        return new ApiError(code, message, Map.of(), LocalDateTime.now());
    }

    public static ApiError validation(Map<String, String> details) {
        return new ApiError("VALIDATION_ERROR", "请求参数校验失败", details, LocalDateTime.now());
    }
}
