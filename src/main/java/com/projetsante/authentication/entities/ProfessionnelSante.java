package com.projetsante.authentication.entities;
import jakarta.persistence.*;
import lombok.*;
@Entity
@Table(name = "professionnel_sante")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class ProfessionnelSante {
    @Id
    @Column(name = "id_personne", length = 8)
    private String idPersonne;
    @OneToOne(cascade = CascadeType.ALL)
    @MapsId
    @JoinColumn(name = "id_personne")
    private Personne personne;
    @OneToOne
    @JoinColumn(name = "identifiant", referencedColumnName = "identifiant", nullable = false)
    private CompteUtilisateur compte;
    @Column(name = "id_compte", nullable = false)
    private Long idCompte;
    @Column(name = "nom_complet", nullable = false, length = 100)
    private String nomComplet;
    @Column(name = "profession", nullable = false, length = 120)
    private String profession;
}
