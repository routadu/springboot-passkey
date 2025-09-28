package com.akrdev.springpasskey.mapper.user;

import com.akrdev.springpasskey.model.user.User;
import com.akrdev.springpasskey.model.user.UserDto;
import org.springframework.stereotype.Service;

import java.util.function.Function;

@Service
public class UserDtoMapper implements Function<User, UserDto> {
    @Override
    public UserDto apply(User user) {
        return UserDto.builder()
                .username(user.getUsername())
                .email(user.getEmail())
                .name(user.getName())
                .build();
    }
}
