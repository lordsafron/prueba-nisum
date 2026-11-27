package com.hm.pruebanisum.app.mapper;

import com.hm.pruebanisum.app.models.dto.PhoneDto;
import com.hm.pruebanisum.app.models.dto.UserRequestDto;
import com.hm.pruebanisum.app.models.dto.UserResponseDto;
import com.hm.pruebanisum.app.models.entities.Phone;
import com.hm.pruebanisum.app.models.entities.Usuario;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public final class UsuarioMapper {

    private UsuarioMapper() {}

    public static Usuario dtoToEntity(UserRequestDto userRequestDto) {
        return Usuario.builder()
                .email(userRequestDto.email())
                .name(userRequestDto.name())
                .password(userRequestDto.password())
                .phones(toPhones(userRequestDto.phones()))
                .active(true)
                .build();
    }

    public static UserResponseDto entityToDto(Usuario usuario, String token) {
        return UserResponseDto.builder()
                .id(usuario.getId())
                .created(usuario.getCreatedAt())
                .modified(usuario.getUpdateAt())
                .lastLogin(usuario.getLastLogin())
                .token(token)
                .active(usuario.isActive())
                .build();
    }

    public static Usuario requestDtoToEntity(UserRequestDto userRequestDto, Usuario usuario) {
        usuario.setName(userRequestDto.name());
        usuario.setPassword(userRequestDto.password());
        usuario.addPhones(toPhones(userRequestDto.phones()));
        return usuario;
    }

    public static UserResponseDto entitiyUpdatedToDto(Usuario usuario, String token) {
        return entityToDto(usuario, token);
    }

    // La lista debe ser mutable (no usar Stream.toList()): JPA la administra y addPhones la modifica
    private static List<Phone> toPhones(List<PhoneDto> phones) {
        return phones.stream()
                .map(dto -> Phone.builder()
                        .cityCode(dto.citycode())
                        .number(dto.number())
                        .contryCode(dto.contrycode())
                        .build())
                .collect(Collectors.toCollection(ArrayList::new));
    }

}
