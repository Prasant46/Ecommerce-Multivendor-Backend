package com.ecommerce.response;

import com.ecommerce.domain.USER_ROLE;
import lombok.Data;

@Data
public class AuthResponse {
    private String success;
    private String message;
    private String jwt;
    private USER_ROLE role;
}
