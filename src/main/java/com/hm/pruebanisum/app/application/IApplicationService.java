package com.hm.pruebanisum.app.application;

import com.hm.pruebanisum.app.models.dto.UserRequestDto;
import com.hm.pruebanisum.app.models.dto.UserResponseDto;

public interface IApplicationService {

    UserResponseDto createUser(UserRequestDto userRequestDto);

    UserResponseDto updateUser(UserRequestDto userRequestDto, String token);

    UserResponseDto changeStatusUser(String email, String token);
}
