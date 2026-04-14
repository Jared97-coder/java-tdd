package com.axity.tdd;

import java.util.HashMap;
import java.util.Map;

/**
 * Emulador de servicio LDAP para pruebas
 */
public class LdapEmulator {
    private Map<String, String> users;

    public LdapEmulator() {
        this.users = new HashMap<>();
        // Inicializamos con usuarios de prueba
        this.users.put("gsegura", "password");
    }

    /**
     * Valida si un usuario existe en el directorio LDAP
     * @param username nombre de usuario
     * @param password contraseña
     * @return true si las credenciales son válidas
     */
    public boolean isValid(String username, String password) {
        if (username == null || password == null) {
            return false;
        }
        
        String storedPassword = this.users.get(username);
        if (storedPassword == null) {
            return false;
        }
        
        return storedPassword.equals(password);
    }

    /**
     * Verifica si un usuario existe en el directorio
     * @param username nombre de usuario
     * @return true si el usuario existe
     */
    public boolean exists(String username) {
        return username != null && this.users.containsKey(username);
    }
}
