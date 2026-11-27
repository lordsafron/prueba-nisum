package com.hm.pruebanisum.app.models.dto;

import lombok.Builder;

@Builder
public record PhoneDto(
        String number,
        String citycode,
        String contrycode
) {
}
