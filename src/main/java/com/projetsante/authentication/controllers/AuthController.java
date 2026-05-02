package com.projetsante.authentication.controllers;

import com.projetsante.authentication.resources.CreateCompteResource;
import com.projetsante.authentication.resources.LoginResource;
import com.projetsante.authentication.resources.TokenResource;
import com.projetsante.authentication.services.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    // POST /auth/login â†’ renvoie un token JWT
    @PostMapping("/login")
    public ResponseEntity<TokenResource> login(@RequestBody LoginResource loginResource) {
        return ResponseEntity.ok(authService.connecter(loginResource));
    }

    // POST /auth/register â†’ crÃ©e un nouveau compte professionnel
    @PostMapping("/register")
    public ResponseEntity<Void> register(@RequestBody CreateCompteResource resource) {
        authService.creerCompte(resource);
        return ResponseEntity.ok().build();
    }
}
