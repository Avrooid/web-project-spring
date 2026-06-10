package com.flashframe.dto.review;

import java.time.LocalDateTime;

public record ReviewResponse(
        Long id,
        String authorName,
        Integer rating,
        String text,
        LocalDateTime createdAt
) {
}
