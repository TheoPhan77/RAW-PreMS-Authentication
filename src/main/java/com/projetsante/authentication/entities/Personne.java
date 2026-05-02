package com.projetsante.authentication.entities;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
@Entity
@Table(name = "personne")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class Personne {
    @Id
    @Column(name = "id_personne", length = 8)
    private String idPersonne;
    @Column(nullable = false, length = 50)
    private String nom;
    @Column(nullable = false, length = 50)
    private String prenom;
    @Column(name = "nom_complet", nullable = false, length = 100)
    private String nomComplet;
    @Column(name = "type_personne", nullable = false, length = 40)
    private String typePersonne;
    @Column(name = "date_naissance", nullable = false)
    private LocalDate dateNaissance;
    @Column(name = "id_sexe", nullable = false, length = 1)
    private String sexe;
    @Column(length = 200)
    private String adresse;
    @Column(length = 15)
    private String telephone;
}
