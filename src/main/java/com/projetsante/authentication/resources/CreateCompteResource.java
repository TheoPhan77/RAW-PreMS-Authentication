package com.projetsante.authentication.resources;

import lombok.Data;

@Data
public class CreateCompteResource {
    private String identifiant;
    private String motDePasse;
    private String role;
    private String nomComplet;
    private String profession;
}
