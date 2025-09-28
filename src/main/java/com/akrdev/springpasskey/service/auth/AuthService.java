package com.akrdev.springpasskey.service.auth;

import com.akrdev.springpasskey.model.auth.LoginRequest;
import com.akrdev.springpasskey.model.auth.RegistrationRequest;
import com.akrdev.springpasskey.model.user.UserDto;

public interface AuthService {
    UserDto register(RegistrationRequest request);
    UserDto login(LoginRequest request);
}
