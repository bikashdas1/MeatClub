package com.poultry.backend.controller;

import lombok.Data;

@Data
public class LoginRequest {
    private String phone;
    private String password;
}