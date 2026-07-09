package com.supdevinci.ecommerce_backoffice.dtos;

import lombok.Data;

@Data
public class LoginRequest {
    private String username;
    private String password;
}