package com.hm.pruebanisum.app.models.enums;

import com.hm.pruebanisum.app.exceptions.BadRequestException;

import java.util.Arrays;

public enum DocumentTypeEnum {

    CC,
    CE,
    PA,
    UNKNOWN;

    public static DocumentTypeEnum fromString(String value) {
        return Arrays.stream(values())
                .filter(v -> v.name().equalsIgnoreCase(value))
                .findFirst()
                //En caso que sea optional
                //.orElseGet(() -> UNKNOWN);
                // En caso que se deba retornar un error
                .orElseThrow(() -> new BadRequestException("documentType no permitido"));
    }

}
