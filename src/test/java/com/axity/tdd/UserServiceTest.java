package com.axity.tdd;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class UserServiceTest {
    
    private UserService userService;
    private LdapService ldapService;
    
    @BeforeEach
    public void setUp() {
        this.ldapService = new MockLdapService();
        this.userService = new UserServiceImpl(ldapService);
    }
    
    @Test
    public void testValidate() {
        User user = new User("gsegura", "password");
        boolean result = userService.validate(user);
        assertTrue(result, "El usuario con credenciales válidas debe ser validado");
    }
    
    @Test
    public void testValidate_invalidPassword() {
        User user = new User("gsegura", "123");
        boolean result = userService.validate(user);
        assertFalse(result, "El usuario con contraseña inválida no debe ser validado");
    }
    
    @Test
    public void testValidate_userNotFound() {
        User user = new User("invalidUser", "validPassword123");
        boolean result = userService.validate(user);
        assertFalse(result, "El usuario no encontrado no debe ser validado");
    }
    
    @Test
    public void testValidate_null() {
        boolean result = userService.validate(null);
        assertFalse(result, "Un usuario nulo no debe ser validado");
    }
    
    @Test
    public void testValidate_usernameNull() {
        User user = new User(null, "validPassword123");
        boolean result = userService.validate(user);
        assertFalse(result, "Un usuario con username nulo no debe ser validado");
    }
    
    @Test
    public void testValidate_passwordNull() {
        User user = new User("validUser", null);
        boolean result = userService.validate(user);
        assertFalse(result, "Un usuario con password nulo no debe ser validado");
    }
}
