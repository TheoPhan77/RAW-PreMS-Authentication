package com.projetsante.authentication.resources;

import lombok.Data;

@Data
public class LoginResource {
    private String identifiant;
    private String motDePasse;
}
