// LoginRequest.java
package com.zegel.gestion.dto;

import lombok.Data;

@Data
public class LoginRequest {
    private String email;
    private String password;
}