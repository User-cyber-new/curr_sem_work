package org.example.mebkuch.application.dto;

import org.example.mebkuch.api.dto.UserDto;

public record LoginResultRecord(UserDto userDto, String jwt) {}
