package com.projetsante.authentication.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "compte_utilisateur")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CompteUtilisateur {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_compte")
    private Long id;

    @Column(name = "identifiant", nullable = false, unique = true)
    private String identifiant;

    @Column(name = "mot_de_passe_hash", nullable = false)
    private String motDePasseHash;

    @Column(name = "role", nullable = false, length = 50)
    private String role; // medecin, sage_femme, admin, etc.

    @Builder.Default
    @Column(name = "est_actif", nullable = false)
    private Boolean estActif = true;
}
