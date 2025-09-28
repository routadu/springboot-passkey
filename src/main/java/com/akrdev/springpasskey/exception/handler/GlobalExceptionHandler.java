package com.akrdev.springpasskey.exception.handler;

import com.akrdev.springpasskey.exception.InvalidUserException;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(InvalidUserException.class)
    public String handleInvalidUserException(InvalidUserException invalidUserException, Model model){
        model.addAttribute("message", invalidUserException.getMessage());
        model.addAttribute("statusCode", 400);
        return "error-page";
    }
}
