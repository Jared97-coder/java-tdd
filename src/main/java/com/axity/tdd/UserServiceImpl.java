package com.axity.tdd;

import java.util.HashMap;
import java.util.Map;

public class UserServiceImpl implements UserService {
    private Map<String, String> users; // Simulamos una base de datos de usuarios

    public UserServiceImpl() {
        // Inicializamos la "base de datos" con un usuario válido
        users = new HashMap<>();
        users.put("gsegura", "password"); // Usuario válido para las pruebas
    }

    @Override
    public boolean validate(User user) {
        // Validamos que el usuario no sea nulo
        if (user == null) {
            return false;
        }
        
        // Validamos que el username no sea nulo
        if (user.getUsername() == null) {
            return false;
        }
        
        // Validamos que el password no sea nulo
        if (user.getPassword() == null) {
            return false;
        }
        
        // Verificamos si el usuario existe en la base de datos
        String storedPassword = this.users.get(user.getUsername());

        if (storedPassword == null) {
            return false;
        }
        
        return storedPassword.equals(user.getPassword()); 
    }
}
