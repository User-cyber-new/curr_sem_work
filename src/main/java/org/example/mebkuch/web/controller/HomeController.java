package org.example.mebkuch.web.controller;

import lombok.AllArgsConstructor;
import org.example.mebkuch.api.dto.UserDto;
import org.example.mebkuch.infrastructure.security.jwt.JwtService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/")
@AllArgsConstructor
public class HomeController {

    private JwtService jwtService;

//    @GetMapping("/")
//    public String index() {
//        return "index";
//    }
//
//    @GetMapping("/catalog")
//    public String catalog() {
//        return "catalog";
//    }
//
//    @GetMapping("/kitchens")
//    public String kitchens() {
//        return "kitchens";
//    }
//
//    @GetMapping("/lighting")
//    public String lighting() {
//        return "lighting";
//    }
//
//    @GetMapping("/about")
//    public String about() {
//        return "about";
//    }
//
//    @GetMapping("/contacts")
//    public String contacts() {
//        return "contacts";
//    }
//
//    @GetMapping("/login")
//    public String login() {
//        return "login";
//    }

//    тестовый метод. Проверяю что jwt могу достать из cookie -> пользователь аутентифицирован.
//    Думаю можно еще проверить, что пользователь не в системе - не ацтентифицирован
//    например если jwt==null. Также стоит добавить Optional

    @GetMapping("/about-me")
    @ResponseBody
    public UserDto aboutMe(@CookieValue(value = "json-web-token") String jwt){
        String email = jwtService.extractEmail(jwt);

        return UserDto.builder()
                .email(email)
                .build();
    }
}

