package com.hm.pruebanisum.app.models.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Builder;

import java.util.List;

@Builder
public record UserRequestDto(
        String name,
        @NotNull
        @Pattern(regexp = "^(.+)@(.+)$", message = "formato incorrecto")
        String email,
        @NotNull
        @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*[0-9]{2})[A-Za-z\\d]{8,}$", message = "formato incorrecto")
        String password,
        List<PhoneDto> phones
) {
}
