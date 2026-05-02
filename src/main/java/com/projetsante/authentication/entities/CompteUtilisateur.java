package com.projetsante.authentication.entities;
import jakarta.persistence.*;
import lombok.*;
@Entity
@Table(name = "compte_utilisateur")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class CompteUtilisateur {
    @Id
    @Column(name = "identifiant", length = 30)
    private String identifiant;
    @Column(name = "id_compte", insertable = false, updatable = false)
    private Long idCompte;
    @Column(name = "mot_de_passe_hash", nullable = false)
    private String motDePasseHash;
    @Column(name = "role", nullable = false, length = 50)
    private String role;
    @Builder.Default
    @Column(name = "est_actif", nullable = false)
    private Boolean estActif = true;
}
