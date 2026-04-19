package org.example.mebkuch.api.controller;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.mebkuch.api.dto.UserDto;
import org.example.mebkuch.api.mapper.UserDtoModelMapper;
import org.example.mebkuch.application.dto.LoginResultRecord;
import org.example.mebkuch.application.usecase.UserRegistrationWithPasswordUseCase;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@Slf4j
@RestController
@RequestMapping("/api/registration")
@RequiredArgsConstructor
public class RegistrationController {

    private final UserRegistrationWithPasswordUseCase userRegistrationWithPasswordUseCase;

    @PostMapping("/register-with-password")
    public ResponseEntity<UserDto> register(@RequestBody UserDto userDto){
        LoginResultRecord loginResultRecord = userRegistrationWithPasswordUseCase.register(UserDtoModelMapper.toModel(userDto));

        ResponseCookie responseCookie = ResponseCookie.from("json-web-token", loginResultRecord.jwt())
                .path("/")
                .httpOnly(true)
                .build();

        return ResponseEntity.ok()
                .header("Set-Cookie", responseCookie.toString())
                .body(loginResultRecord.userDto());
    }
}