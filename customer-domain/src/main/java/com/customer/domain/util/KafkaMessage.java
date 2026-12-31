package com.customer.domain.util;

import java.time.LocalDateTime;

public record KafkaMessage(
        String message,
        Long id,
        String username,
        String email,
        String status,
        LocalDateTime createdAt
) {
}
