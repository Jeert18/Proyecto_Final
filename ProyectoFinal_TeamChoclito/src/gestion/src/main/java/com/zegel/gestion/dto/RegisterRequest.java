package com.zegel.gestion.dto;

import lombok.Data;

import java.util.Set;

@Data
public class RegisterRequest {
    private String nombre;
    private String email;
    private String password;

    /**
     * Opcional. Ejemplos de valores esperados: "admin" o "user"
     * (también acepta "ROLE_ADMIN"/"ROLE_USER").
     */
    private Set<String> roles;
}
