package com.ejemplo.sgipec.controller;

import com.ejemplo.sgipec.model.User;
import com.ejemplo.sgipec.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/login")
    public String login(@RequestBody User user) {
        if (userService.authenticate(user.getUsername(), user.getPassword())) {
            return "Autenticación exitosa";
        } else {
            return "Nombre de usuario o contraseña incorrectos";
        }
    }
}
