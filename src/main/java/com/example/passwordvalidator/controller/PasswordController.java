package com.example.passwordvalidator.controller;

import com.example.passwordvalidator.service.PasswordValidator;
import com.example.passwordvalidator.service.DefaultPasswordValidator;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/password")
public class PasswordController {

    private final PasswordValidator validator = new DefaultPasswordValidator();

    @PostMapping("/validate")
    public boolean validate(@RequestBody String password) {
        return validator.isValid(password);
    }
}
