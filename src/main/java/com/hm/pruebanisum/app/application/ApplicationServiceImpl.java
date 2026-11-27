package com.hm.pruebanisum.app.application;

import com.hm.pruebanisum.app.exceptions.BusinessException;
import com.hm.pruebanisum.app.mapper.UsuarioMapper;
import com.hm.pruebanisum.app.models.dto.UserRequestDto;
import com.hm.pruebanisum.app.models.dto.UserResponseDto;
import com.hm.pruebanisum.app.models.entities.OauthAccessToken;
import com.hm.pruebanisum.app.services.IOauthAccessTokenService;
import com.hm.pruebanisum.app.services.IUserService;
import com.hm.pruebanisum.app.util.JWTTokenManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ApplicationServiceImpl implements IApplicationService {

    private final IUserService userService;
    private final IOauthAccessTokenService oauthAccessTokenService;
    private final JWTTokenManager jwtTokenManager;

    @Override
    @Transactional
    public UserResponseDto createUser(UserRequestDto userRequestDto) {
        if (userService.findByEmail(userRequestDto.email()).isPresent()) {
            throw new BusinessException("El correo ya registrado");
        }

        var usuario =
                userService.save(UsuarioMapper.dtoToEntity(userRequestDto));

        var oauthAccessToken = oauthAccessTokenService.save(
                OauthAccessToken.builder()
                        .authenticationId(usuario.getId())
                        .token(jwtTokenManager.createJWT(UUID.randomUUID().toString(), usuario.getId(), usuario.getEmail()))
                        .build()
        );
        return UsuarioMapper.entityToDto(usuario, oauthAccessToken.getToken());
    }

    @Override
    @Transactional
    public UserResponseDto updateUser(UserRequestDto userRequestDto, String token) {
        var usuarioBD = userService.findByEmail(userRequestDto.email())
                .orElseThrow(() -> new BusinessException("El Usuario %s no existe".formatted(userRequestDto.email())));

        if (!usuarioBD.isActive()) {
            throw new BusinessException("El usuario %s se encuentra inactivo".formatted(userRequestDto.email()));
        }

        var usuarioUpdated =
                userService.save(UsuarioMapper.requestDtoToEntity(userRequestDto, usuarioBD));

        return UsuarioMapper.entitiyUpdatedToDto(usuarioUpdated, token);
    }

    @Override
    @Transactional
    public UserResponseDto changeStatusUser(String email, String token) {
        var usuarioBD = userService.findByEmail(email)
                .orElseThrow(() -> new BusinessException("El Usuario %s no existe".formatted(email)));

        if (!usuarioBD.isActive()) {
            throw new BusinessException("El Usuario %s ya está inactivo".formatted(email));
        }
        usuarioBD.setActive(false);
        var usuarioUpdated = userService.save(usuarioBD);

        return UsuarioMapper.entitiyUpdatedToDto(usuarioUpdated, token);
    }

}
