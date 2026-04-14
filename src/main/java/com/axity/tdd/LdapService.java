package com.axity.tdd;

/**
 * Interfaz para servicios de autenticación LDAP
 */
public interface LdapService {
    /**
     * Autentica un usuario contra el servicio LDAP
     * @param user usuario a autenticar
     * @return true si la autenticación fue exitosa
     */
    boolean authenticate(User user);
}
