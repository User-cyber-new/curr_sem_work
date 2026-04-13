package org.example.mebkuch.api.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Builder
@Getter
@Setter
public class UserDto {
    private Long id;
    private String name;
    private String surname;
    private String password;
    private String email;
    private String telephoneNumber;
}
