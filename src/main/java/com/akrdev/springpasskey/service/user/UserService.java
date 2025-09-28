package com.akrdev.springpasskey.service.user;


import com.akrdev.springpasskey.model.user.UserDto;
import com.akrdev.springpasskey.model.auth.RegistrationRequest;
import com.akrdev.springpasskey.model.user.User;

import java.util.Optional;

public interface UserService {

    UserDto save(User user);
    Optional<User> findByUsername(String username);
    User findByUsernameOrThrow(String username);
    Optional<User> findByEmail(String email);
    User findByEmailOrThrow(String email);
    boolean deleteByUsername(String username);

}
