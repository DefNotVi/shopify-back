package cl.back.shopify.controller;

import cl.back.shopify.model.LoginRequest;
import cl.back.shopify.model.AuthResponse;
import cl.back.shopify.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        // Validación manual nativa para evitar usar librerías externas rotas
        if (loginRequest.getUsername() == null || loginRequest.getPassword() == null ||
            loginRequest.getUsername().trim().isEmpty() || loginRequest.getPassword().trim().isEmpty()) {
            return ResponseEntity.badRequest().body("El usuario y la contraseña son obligatorios");
        }
        
        AuthResponse response = authService.autenticar(loginRequest);
        return ResponseEntity.ok(response);
    }
}