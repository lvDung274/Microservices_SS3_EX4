package com.example.order.models.dto.wrapper;

import java.time.LocalDateTime;

public record ApiResponseError(
        LocalDateTime timestamp,
        int status,
        String error,
        String message
) {
}
