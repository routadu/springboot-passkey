package com.akrdev.springpasskey.service.user.validation;

import com.akrdev.springpasskey.exception.InvalidUserException;
import com.akrdev.springpasskey.model.user.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.regex.Pattern;

@Component
@RequiredArgsConstructor
public class UserValidationService {

    public boolean validateUsername(String username) {
        return Pattern.matches("^[a-zA-Z0-9-]{4,20}$", username);
    }

    public boolean validatePassword(String password) {
        return Pattern.matches("^(?=.*[a-z])(?=.*[A-Z])(?=.*[@$#-])[A-Za-z\\d@$#-]{8,16}$", password);
    }

    public boolean validateEmail(String email) {
        return Pattern.matches("^[a-zA-Z0-9._%+-]{1,30}@[a-zA-Z0-9.-]{1,13}\\.[a-zA-Z]{2,5}$", email);
    }

    private boolean validateName(String name){
        return Pattern.matches("^(?=.{3,50}$)[a-zA-Z]+(?: [a-zA-Z]+)*$",  name);
    }

    public boolean validate(User user){
        if(user == null)
            throw InvalidUserException.emptyUser();
        if( user.getUsername() == null ||
            user.getUsername().isEmpty() ||
            !validateUsername(user.getUsername())
        )
            throw InvalidUserException.invalidUsername();
        if(
            user.getPassword() == null ||
            user.getPassword().isEmpty() ||
            !validatePassword(user.getPassword())
        )
            throw InvalidUserException.invalidPassword();

        if(
            user.getEmail() == null ||
            user.getEmail().isEmpty() ||
            !validateEmail(user.getEmail())
        )
            throw InvalidUserException.invalidEmail();

        if(
            user.getName() == null ||
            user.getName().isEmpty() ||
            !validateName(user.getName())
        )
            throw InvalidUserException.invalidName();

        return true;
    }
}
