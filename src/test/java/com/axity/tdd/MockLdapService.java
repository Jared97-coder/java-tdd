package com.axity.tdd;

import java.util.HashMap;
import java.util.Map;

/**
 * Mock del servicio LDAP para pruebas unitarias
 */
public class MockLdapService implements LdapService {
    private Map<String, String> users;

    public MockLdapService() {
        this.users = new HashMap<>();
        // Inicializamos con usuarios de prueba
        this.users.put("gsegura", "password");
    }

    @Override
    public boolean authenticate(User user) {
        if (user == null) {
            return false;
        }
        
        if (user.getUsername() == null || user.getPassword() == null) {
            return false;
        }
        
        String storedPassword = this.users.get(user.getUsername());
        return storedPassword != null && storedPassword.equals(user.getPassword());
    }
}
