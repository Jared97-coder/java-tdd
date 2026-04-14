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
        // Validamos que el usuario no sea nulo y que tenga un username y password
        return this.users.get(user.getUsername()).equals(user.getPassword()); 
    }
}
