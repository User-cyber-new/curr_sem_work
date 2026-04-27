package org.example.mebkuch.api.controller;

import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.mebkuch.api.dto.UserDto;
import org.example.mebkuch.api.mapper.UserDtoModelMapper;
import org.example.mebkuch.application.dto.LoginResultRecord;
import org.example.mebkuch.application.usecase.UserAuthUseCase;
import org.example.mebkuch.domain.service.ITokenProvider;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Slf4j
public class AuthController {

    private final UserAuthUseCase userAuthUseCase;
    private final ITokenProvider jwtTokenService;

    @GetMapping("/google")
    public void redirect(HttpServletResponse response) throws IOException {
        log.info("началась регистрация через google");
        response.sendRedirect(userAuthUseCase.buildGoogleOAuthUrl());
    }

    @GetMapping("/callback")
    public ResponseEntity<UserDto> callback(@RequestParam("code") String code) {
        log.info("сохраняю пользователя в бд");
        LoginResultRecord loginResultRecord = userAuthUseCase.loginWithGoogle(code);

        ResponseCookie responseCookie = generateResponseCookie(loginResultRecord);

        return ResponseEntity.ok()
                .header("Set-Cookie", responseCookie.toString())
                .body(loginResultRecord.userDto());
    }

    // Вход с паролем
    @PostMapping("/login")
    public ResponseEntity<UserDto> login(@RequestBody UserDto userDto){

        LoginResultRecord loginResultRecord = userAuthUseCase.loginWithUserFields(UserDtoModelMapper.toModel(userDto));

        ResponseCookie responseCookie = generateResponseCookie(loginResultRecord);

        log.info(responseCookie.toString());

        return ResponseEntity.ok()
                .header("Set-Cookie", responseCookie.toString())
                .body(loginResultRecord.userDto());
    }

    // Ну теперь jwt работает корректно: осталось подумать над сборокй jwt - формирование payload в частности
    // вынести все переменные в окржуение
    @GetMapping("/about-me")
    public ResponseEntity<UserDto> getUser(@CookieValue("json-web-token") String jwt){
        String email = jwtTokenService.extractEmail(jwt);
        String fullname = jwtTokenService.extractFullname(jwt);

        UserDto userDto = UserDto.builder()
                .fullname(fullname)
                .email(email)
                .build();

        return ResponseEntity.ok().body(userDto);
    }


    private ResponseCookie generateResponseCookie(LoginResultRecord loginResultRecord){

        // 4 дня поставил - время жизни Cookie
        long masAgeSeconds = 60 * 60 * 24 * 4;

        ResponseCookie responseCookie = ResponseCookie.from("json-web-token", loginResultRecord.jwt())
                .httpOnly(true)
                .path("/")
                .maxAge(masAgeSeconds )
                .build();

        return responseCookie;
    }

}





//    реализовать методы для обработки запросов на вход в систему,
//    отправлять jwt, который глобально хранится в cookie на стороне клиента
//    проверять jwt при каждом запросе к защищенным ресурсам,
//    где требуется аутентификация.
//    Если пользователь не

//    ВОПРОСЫ: проверять при каждм запросе jwt? По идее у нас сть Authentication, который отвечает за
//    аутентифиацию пользоваетля. Думаю нужно отправить один раз такой запрос, в котором содержится jwt:
//    проверить его: если все окей, то объект Authenticated становится аутентифицированным, то есть при запросах
//    где будем выдергивать authentication, будем проверять этот объект.

//    Когда заходим с другого браузера например, Введенные пользователем данные достаем из базы данных,
//    Но что делать с Oauth через Google APi. Типо обращаться к Google API то ли.

