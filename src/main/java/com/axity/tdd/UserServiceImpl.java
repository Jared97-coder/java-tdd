package com.axity.tdd;

public class UserServiceImpl implements UserService {
    private LdapEmulator ldapEmulator;

    public UserServiceImpl() {
        // Inicializamos con el emulador de LDAP
        this.ldapEmulator = new LdapEmulator();
    }

    public UserServiceImpl(LdapEmulator ldapEmulator) {
        // Constructor para inyección de dependencias (útil para testing)
        this.ldapEmulator = ldapEmulator;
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
        
        // Delegamos la validación al servicio LDAP
        return ldapEmulator.isValid(user.getUsername(), user.getPassword()); 
    }
}
