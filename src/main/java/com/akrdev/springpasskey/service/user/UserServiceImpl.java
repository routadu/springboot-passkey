package com.akrdev.springpasskey.service.user;

import com.akrdev.springpasskey.mapper.user.RegistrationRequestUserMapper;
import com.akrdev.springpasskey.model.user.UserDto;
import com.akrdev.springpasskey.model.auth.RegistrationRequest;
import com.akrdev.springpasskey.model.user.User;
import com.akrdev.springpasskey.repository.UserRepository;
import com.akrdev.springpasskey.service.user.validation.UserValidationService;
import com.akrdev.springpasskey.user.UserNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserDto save(User user) {
        User savedUser = userRepository.save(user);
        return UserDto.builder()
                .username(savedUser.getUsername())
                .email(savedUser.getEmail())
                .name(savedUser.getName())
                .build();
    }

    @Override
    public Optional<User> findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    @Override
    public User findByUsernameOrThrow(String username) {
        return findByUsername(username)
                .orElseThrow(() -> UserNotFoundException.userNotFound(username));
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    @Override
    public User findByEmailOrThrow(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> UserNotFoundException.userNotFoundWithEmail(email));
    }

    @Override
    public boolean deleteByUsername(String username) {
        //TODO: permission check
        userRepository.deleteById(username);
        return true;
    }
}
