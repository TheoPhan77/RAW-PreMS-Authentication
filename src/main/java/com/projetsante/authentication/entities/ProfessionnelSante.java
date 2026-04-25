package com.projetsante.authentication.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "professionnel_sante")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProfessionnelSante {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_professionnel")
    private Long id;

    @OneToOne
    @JoinColumn(name = "id_compte", nullable = false)
    private CompteUtilisateur compte;

    @Column(name = "nom_complet", nullable = false)
    private String nomComplet;

    @Column(name = "profession", nullable = false)
    private String profession;
}
