package com.akrdev.springpasskey.user;

public class UserNotFoundException extends RuntimeException{
    public UserNotFoundException(String message) {
        super(message);
    }

    public static UserNotFoundException userNotFound(String username){
        return new UserNotFoundException("User not found with username: " + username);
    }

    public static UserNotFoundException userNotFoundWithEmail(String email){
        return new UserNotFoundException("User not found with email: " + email);
    }
}
