package com.akrdev.springpasskey.service.auth;

import com.akrdev.springpasskey.exception.AuthenticationException;
import com.akrdev.springpasskey.mapper.user.RegistrationRequestUserMapper;
import com.akrdev.springpasskey.mapper.user.UserDtoMapper;
import com.akrdev.springpasskey.model.auth.LoginRequest;
import com.akrdev.springpasskey.model.auth.RegistrationRequest;
import com.akrdev.springpasskey.model.user.User;
import com.akrdev.springpasskey.model.user.UserDto;
import com.akrdev.springpasskey.service.user.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserService userService;
    private final PasswordEncoder passwordEncoder;
    private final RegistrationRequestUserMapper requestUserMapper;
    private final UserDtoMapper userDtoMapper;


    public void setupNewUser(User user){
        user.setRole("USER");
        user.setEnabled(true);
        user.setAccountNonExpired(true);
        user.setCredentialsNonExpired(true);
        user.setAccountNonLocked(true);
    }

    @Override
    public UserDto register(RegistrationRequest request) {
        User user = requestUserMapper.apply(request);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        setupNewUser(user);
        return userService.save(user);
    }

    @Override
    public UserDto login(LoginRequest request) {
        request.setPassword(passwordEncoder.encode(request.getPassword()));
        User user = userService.findByUsernameOrThrow(request.getUsername());

        if(!user.getPassword().equals(request.getPassword())) {
            throw AuthenticationException.invalidPassword();
        } else if (!user.isEnabled()){
            throw AuthenticationException.accountDisabled();
        } else if (!user.isAccountNonLocked()){
            throw AuthenticationException.accountLocked();
        } else if (!user.isAccountNonExpired()){
            throw AuthenticationException.accountExpired();
        } else if (!user.isCredentialsNonExpired()){
            throw AuthenticationException.credentialsExpired();
        }

        return userDtoMapper.apply(user);

    }
}
