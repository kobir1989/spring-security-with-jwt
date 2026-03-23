package com.kabir.springSecEx.models;

import lombok.Data;

@Data
public class LoginRequest {
    private String email;
    private String password;
}
