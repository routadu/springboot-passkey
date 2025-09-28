package com.akrdev.springpasskey.exception;

public class AuthenticationException extends RuntimeException {
    public AuthenticationException(String message) {
        super(message);
    }

    public static AuthenticationException invalidPassword(){
        return new AuthenticationException("Invalid password");
    }

    public static AuthenticationException accountDisabled(){
        return new AuthenticationException("Account is disabled");
    }

    public static AuthenticationException accountLocked(){
        return new AuthenticationException("Account is locked");
    }

    public static AuthenticationException accountExpired(){
        return new AuthenticationException("Account has expired");
    }

    public static AuthenticationException credentialsExpired(){
        return new AuthenticationException("Credentials have expired");
    }
}
