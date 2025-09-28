package com.akrdev.springpasskey.model.auth;

import jakarta.validation.constraints.Pattern;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class LoginRequest {
    
    @Pattern(regexp = "^[a-zA-Z0-9-]{4,20}$")
    private String username;
    @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*[@$#-])[A-Za-z\\d@$#-]{8,16}$")
    private String password;
}
