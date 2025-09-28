package com.akrdev.springpasskey.mapper.user;

import com.akrdev.springpasskey.model.user.User;
import com.akrdev.springpasskey.model.auth.RegistrationRequest;
import org.springframework.stereotype.Service;

import java.util.function.Function;

@Service
public class RegistrationRequestUserMapper implements Function<RegistrationRequest, User> {
    @Override
    public User apply(RegistrationRequest request) {
        return User.builder()
                .username(request.getUsername())
                .password(request.getPassword())
                .email(request.getEmail())
                .name(request.getName())
                .build();
    }
}
