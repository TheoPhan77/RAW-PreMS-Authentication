package com.projet.sante.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "questionnaire")
public class Questionnaire {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id_questionnaire")
    private UUID id;

    @Column(name = "id_patiente", nullable = false)
    private UUID patienteId;

    @Column(name = "date_creation")
    private LocalDateTime dateCreation;

    @Column(name = "date_modification")
    private LocalDateTime dateModification;

    @Column(name = "statut")
    @Enumerated(EnumType.STRING)
    private Statut statut = Statut.BROUILLON;

    // Informations démographiques
    @Column(name = "date_accouchement_prevue")
    private LocalDate dateAccouchementPrevue;

    @Column(name = "date_accouchement_effective")
    private LocalDate dateAccouchementEffective;

    @Column(name = "lieu_residence")
    private String lieuResidence;

    @Column(name = "personne_transport")
    private String personneTransport;

    // Âge et facteurs
    @Column(name = "age")
    private Integer age;

    @Column(name = "age_risque")
    private Boolean ageRisque;

    // Grossesse
    @Column(name = "grossesse_multiple")
    private Boolean grossesseMultiple;

    @Column(name = "nombre_grossesses")
    private Integer nombreGrossesses;

    @Column(name = "couple_stable")
    private Boolean coupleStable;

    @Column(name = "grossesse_desire")
    private Boolean grossesseDesire;

    // Mode de vie
    @Column(name = "milieu_vie")
    private String milieuVie;

    @Column(name = "allaitement")
    private Boolean allaitement;

    @Column(name = "alcool")
    private Boolean alcool;

    // Symptômes et signes
    @Column(name = "imc")
    private Double imc;

    @Column(name = "saignements")
    private String saignements;

    @Column(name = "fievre")
    private Boolean fievre;

    @Column(name = "febricide_mesure")
    private Double febriciteMesure;

    @Column(name = "ecoulement_liquide")
    private String ecoulementLiquide;

    @Column(name = "depigmentation_peau")
    private Boolean depigmentationPeau;

    // Examen clinique
    @Column(name = "touche_vaginal_perimetre")
    private Integer toucheVaginalPerimetre;

    @Column(name = "touche_vaginal_hauteur_uterine")
    private Integer toucheVaginalHauteurUterine;

    // Observations
    @Column(name = "observance_medicaments")
    private Boolean observanceMedicaments;

    // Pathologies (CPPDN)
    @Column(name = "hypertension_systolique")
    private Integer hypertensionSystolique;

    @Column(name = "hypertension_diastolique")
    private Integer hypertensionDiastolique;

    @Column(name = "dreapanocytose")
    private Boolean dreapanocytose;

    // Diabète
    @Column(name = "diabete_preexistant")
    private Boolean diabetePreexistant;

    @Column(name = "diabete_preexistant_jeun")
    private String diabetePreexistantJeun;

    @Column(name = "diabete_preexistant_post2h")
    private String diabetePreexistantPost2h;

    @Column(name = "diabete_gestationnel")
    private Boolean diabeteGestationnel;

    @Column(name = "diabete_gestationnel_description")
    private String diabeteGestationelDescription;

    // Examens biologiques
    @Column(name = "bandelette")
    private Boolean bandelette;

    @Column(name = "bandelette_observation")
    private String bandelettObservation;

    @Column(name = "echographie")
    private Boolean echographie;

    @Column(name = "echographie_description")
    private String echographieDescription;

    @Column(name = "dosage_bhcg")
    private Boolean dosageBhcg;

    @Column(name = "dosage_bhcg_observation")
    private String dosageBhcgObservation;

    @Column(name = "dose_agglutinines")
    private Boolean doseAgglutinines;

    @Column(name = "dose_agglutinines_observation")
    private String doseAgglutininesObservation;

    @Column(name = "vih")
    private Boolean vih;

    @Column(name = "hepatite")
    private Boolean hepatite;

    @Column(name = "glycemie")
    private Boolean glycemie;

    // Groupes sanguins
    @Column(name = "groupe_sanguin_mere")
    private String groupeSanguinMere;

    @Column(name = "rhesus_mere")
    private String rhesusMere;

    @Column(name = "groupe_sanguin_pere")
    private String groupeSanguinPere;

    @Column(name = "rhesus_pere")
    private String rhesusPere;

    // Position fœtus
    @Column(name = "position_foetus")
    private String positionFoetus;

    // Vaccinations
    @Column(name = "vaccinations")
    private String vaccinations;

    @Column(name = "antecedent_psychiatrique")
    private Boolean antecedentPsychiatrique;

    // Relations avec les antécédents
    @OneToMany(mappedBy = "questionnaire", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<QuestionnaireAntecedentMedical> antecedentsMedicaux;

    @OneToMany(mappedBy = "questionnaire", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<QuestionnaireAntecedentObstetrique> antecedentsObstetrique;

    @OneToMany(mappedBy = "questionnaire", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<QuestionnaireTraitement> traitements;

    @PrePersist
    protected void onCreate() {
        dateCreation = LocalDateTime.now();
        dateModification = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        dateModification = LocalDateTime.now();
    }

    public enum Statut {
        BROUILLON, COMPLET, VALIDE
    }
}
