package com.ejemplo.sgipec.service;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.HashMap;
import java.util.Map;

public class UserService {
    private Map<String, String> users = new HashMap<>();
    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public UserService() {
        // Agregamos un usuario de ejemplo con contraseña hasheada
        users.put("usuarioEjemplo", passwordEncoder.encode("contraseñaSegura"));
    }

    public boolean authenticate(String username, String password) {
        String storedPassword = users.get(username);
        return storedPassword != null && passwordEncoder.matches(password, storedPassword);
    }
}
