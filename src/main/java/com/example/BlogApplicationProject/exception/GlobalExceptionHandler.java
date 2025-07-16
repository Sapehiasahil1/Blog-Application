package com.example.BlogApplicationProject.exception;

import com.example.BlogApplicationProject.exception.custom.DuplicateCredentialException;
import com.example.BlogApplicationProject.exception.custom.ResourceNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public String handleResourceNotFoundException(ResourceNotFoundException resourceNotFoundException, Model model) {
        model.addAttribute("message", resourceNotFoundException.getMessage());
        model.addAttribute("title", HttpStatus.NOT_FOUND);
        return "error-page";
    }

    @ExceptionHandler(DuplicateCredentialException.class)
    public String handleDuplicateCredentialException(DuplicateCredentialException duplicateCredentialException, Model model) {
        model.addAttribute("message", duplicateCredentialException.getMessage());
        model.addAttribute("title", HttpStatus.CONFLICT);
        return "error-page";
    }
}
