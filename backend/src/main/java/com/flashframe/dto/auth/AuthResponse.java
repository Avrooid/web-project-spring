package com.flashframe.dto.auth;

import java.util.Set;

public record AuthResponse(
        Long id,
        String name,
        String email,
        Set<String> roles,
        String token
) {
}
