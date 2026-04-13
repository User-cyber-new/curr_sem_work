package org.example.mebkuch.api.mapper;

import org.example.mebkuch.api.dto.UserDto;
import org.example.mebkuch.domain.models.UserModel;

public class UserDtoModelMapper {

    public static UserDto toDto(UserModel userModel){
        return UserDto.builder()
                .name(userModel.getName())
                .surname(userModel.getSurname())
                .email(userModel.getMail())
                .telephoneNumber(userModel.getTelephoneNumber())
                .build();
    }

    public static UserModel toModel(UserDto userDto){
        return UserModel.builder()
                .name(userDto.getName())
                .surname(userDto.getSurname())
                .password(userDto.getPassword())
                .mail(userDto.getEmail())
                .telephoneNumber(userDto.getTelephoneNumber())
                .build();
    }
}
