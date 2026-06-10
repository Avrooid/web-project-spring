package com.flashframe.dto.studio;

import java.math.BigDecimal;

public record ServiceResponse(
        Long id,
        String title,
        String description,
        BigDecimal price,
        Integer durationMinutes,
        String imageUrl
) {
}
