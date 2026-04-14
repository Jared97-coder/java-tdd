package com.axity.tdd;

public class UserServiceImpl implements UserService {
    private LdapService ldapService;

    public UserServiceImpl() {
        // Constructor por defecto, si se necesita inicialización
    }

    public UserServiceImpl(LdapService ldapService) {
        // Constructor para inyección de dependencias
        this.ldapService = ldapService;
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
        
        // Delegamos la autenticación al servicio LDAP
        return ldapService.authenticate(user);
    }
}
