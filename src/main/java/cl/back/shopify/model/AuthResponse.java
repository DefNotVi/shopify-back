package cl.back.shopify.model;

import lombok.Data;

@Data
public class AuthResponse {
    private String token;

    // 1. Constructor vacío explícito (Requerido por Spring)
    public AuthResponse() {
    }

    // 2. Constructor con argumentos explícito (El que necesita AuthService)
    public AuthResponse(String token) {
        this.token = token;
    }
}