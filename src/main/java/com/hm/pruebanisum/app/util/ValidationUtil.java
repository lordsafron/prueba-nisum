package com.hm.pruebanisum.app.util;

import com.hm.pruebanisum.app.exceptions.BadRequestException;
import org.springframework.validation.BindingResult;

import java.util.stream.Collectors;

public final class ValidationUtil {

    private ValidationUtil() {}

    public static void validateBody(BindingResult result) {
        if (result.hasErrors()) {
            throw new BadRequestException(
                    result.getFieldErrors()
                            .stream()
                            .map(err -> "El campo %s %s".formatted(err.getField(), err.getDefaultMessage()))
                            .collect(Collectors.joining(", "))
            );
        }
    }

}
