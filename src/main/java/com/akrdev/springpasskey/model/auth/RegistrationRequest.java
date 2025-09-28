package com.akrdev.springpasskey.model.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegistrationRequest {

    @Pattern(regexp = "^[a-zA-Z0-9-]{4,20}$")
    private String username;
    @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*[@$#-])[A-Za-z\\d@$#-]{8,16}$")
    private String password;
    @Email
    private String email;
    @Pattern(regexp = "^(?=.{3,50}$)[a-zA-Z]+(?: [a-zA-Z]+)*$")
    private String name;
}