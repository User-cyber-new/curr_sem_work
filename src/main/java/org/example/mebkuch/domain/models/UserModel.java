package org.example.mebkuch.domain.models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import org.springframework.context.annotation.Bean;

@AllArgsConstructor
@Getter
@Setter
@Builder
public class UserModel {
    private String name;
    private String surname;
    private String password;
    private String mail;
    private String telephoneNumber;
    private UserStatus userStatus;
    private UserRole userRole;
}
