package com.akrdev.springpasskey.exception;

public class InvalidUserException extends RuntimeException {

    public InvalidUserException(String message){
        super(message);
    }

    public static InvalidUserException emptyUser(){
        return new InvalidUserException("Empty user is invalid");
    }

    public static InvalidUserException invalidUsername(){
        return new InvalidUserException("Invalid username");
    }

    public static InvalidUserException invalidPassword(){
        return new InvalidUserException("Invalid password");
    }

    public static InvalidUserException invalidEmail(){
        return new InvalidUserException("Invalid email");
    }

    public static InvalidUserException invalidName(){
        return new InvalidUserException("Invalid name");
    }
}
