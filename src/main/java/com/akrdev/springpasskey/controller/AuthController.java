package com.akrdev.springpasskey.controller;

import com.akrdev.springpasskey.mapper.user.UserDtoMapper;
import com.akrdev.springpasskey.model.auth.LoginRequest;
import com.akrdev.springpasskey.model.user.UserDto;
import com.akrdev.springpasskey.model.auth.RegistrationRequest;
import com.akrdev.springpasskey.service.auth.AuthService;
import com.akrdev.springpasskey.service.user.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Controller
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @GetMapping("/register")
    public String registration() {
        return "registration-page";
    }

    @PostMapping("/register")
    public String processRegistration(@RequestBody @Valid RegistrationRequest request, Model model) {
        UserDto userDto = authService.register(request);
        model.addAttribute("user", userDto);
        return "home-page";
    }

    @GetMapping("/login")
    public String login() {
        return "login-page";
    }

    @PostMapping("/login")
    public String processLogin(@RequestBody @Valid LoginRequest request, Model model) {
        UserDto userDto = authService.login(request);
        model.addAttribute("user", userDto);
        return "home-page";
    }

}
