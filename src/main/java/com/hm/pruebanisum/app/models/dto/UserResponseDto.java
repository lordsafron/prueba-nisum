package com.hm.pruebanisum.app.models.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record UserResponseDto(
        String id,
        LocalDateTime created,
        LocalDateTime modified,
        @JsonProperty("last_login")
        LocalDateTime lastLogin,
        String token,
        boolean active
) {
}
