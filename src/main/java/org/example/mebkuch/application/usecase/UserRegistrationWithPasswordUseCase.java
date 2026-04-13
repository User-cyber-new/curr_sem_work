package org.example.mebkuch.application.usecase;

import lombok.RequiredArgsConstructor;
import org.example.mebkuch.domain.exception.UserAlreadyExistsException;
import org.example.mebkuch.domain.repository.IUserRepository;
import org.example.mebkuch.domain.models.UserModel;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserRegistrationWithPasswordUseCase {

    private final IUserRepository IUserRepository;
    private final PasswordEncoder passwordEncoder;

    public void register(UserModel userModel){
        String password = userModel.getPassword();
        userModel.setPassword(passwordEncoder.encode(password));

        if (IUserRepository.isExistByUniqueFields(userModel)){
            throw new UserAlreadyExistsException("ITS EXCEPTION OF STUPUD USER: User with the same unique fields already exists");
        }
        IUserRepository.save(userModel);
    }

}