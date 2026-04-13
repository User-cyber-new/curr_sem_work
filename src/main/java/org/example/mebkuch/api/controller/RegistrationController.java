package org.example.mebkuch.api.controller;

import lombok.RequiredArgsConstructor;
import org.example.mebkuch.api.dto.UserDto;
import org.example.mebkuch.api.mapper.UserDtoModelMapper;
import org.example.mebkuch.application.usecase.RegistrationWithOAuthUseCase;
import org.example.mebkuch.application.usecase.UserRegistrationWithPasswordUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/registration")
@RequiredArgsConstructor
public class RegistrationController {

    private final UserRegistrationWithPasswordUseCase userRegistrationWithPasswordUseCase;
    private RegistrationWithOAuthUseCase registrationWithOAuthUseCase;

    @PostMapping("/register-with-password")
    public ResponseEntity<UserDto> register(@RequestBody UserDto userDto){
        userRegistrationWithPasswordUseCase.register(UserDtoModelMapper.toModel(userDto));
        return ResponseEntity.ok(userDto);
    }

    @PostMapping("/register-with-oauth")
    public ResponseEntity<UserDto> registerWithOAuth(@RequestBody UserDto userDto){
        registrationWithOAuthUseCase.register(UserDtoModelMapper.toModel(userDto));
        return ResponseEntity.ok(userDto);
    }

}
