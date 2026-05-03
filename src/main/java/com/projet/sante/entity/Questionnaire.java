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

    // Lien vers la patiente (VARCHAR(8) — système patient-service)
    @Column(name = "id_patiente", nullable = false, length = 8)
    private String patienteId;

    // Lien vers la grossesse spécifique
    @Column(name = "id_grossesse")
    private Long grossesseId;

    @Column(name = "date_creation")
    private LocalDateTime dateCreation;

    @Column(name = "date_modification")
    private LocalDateTime dateModification;

    @Column(name = "statut")
    @Enumerated(EnumType.STRING)
    private Statut statut = Statut.BROUILLON;

    // === Informations démographiques ===
    @Column(name = "date_accouchement_prevue")
    private LocalDate dateAccouchementPrevue;

    @Column(name = "date_accouchement_effective")
    private LocalDate dateAccouchementEffective;

    @Column(name = "lieu_residence")
    private String lieuResidence;

    @Column(name = "personne_transport")
    private String personneTransport;

    @Column(name = "lieu_prevu_accouchement")
    private String lieuPrevuAccouchement;

    @Column(name = "date_dernieres_regles")
    private LocalDate dateDernierRegles;

    @Column(name = "semaines_amenorrhees")
    private Integer semainesAmenorrhees;

    // === Âge et facteurs de risque ===
    @Column(name = "age")
    private Integer age;

    @Column(name = "age_risque")
    private Boolean ageRisque;

    // === Grossesse ===
    @Column(name = "grossesse_multiple")
    private Boolean grossesseMultiple;

    @Column(name = "nombre_grossesses")
    private Integer nombreGrossesses;

    @Column(name = "couple_stable")
    private Boolean coupleStable;

    @Column(name = "grossesse_desiree")
    private Boolean grossesseDesiree;

    // === Mode de vie ===
    @Column(name = "milieu_vie")
    private String milieuVie;

    @Column(name = "allaitement")
    private String allaitement; // NATUREL, ARTIFICIEL, NON

    @Column(name = "alcool")
    private Boolean alcool;

    // === Groupe sanguin ===
    @Column(name = "groupe_sanguin_mere")
    private String groupeSanguinMere;

    @Column(name = "rhesus_mere")
    private String rhesusMere; // POSITIF, NEGATIF

    @Column(name = "groupe_sanguin_pere")
    private String groupeSanguinPere;

    @Column(name = "rhesus_pere")
    private String rhesusPere; // POSITIF, NEGATIF

    // === Fraterie ===
    @Column(name = "nb_enfants_total")
    private Integer nbEnfantsTotal;

    @Column(name = "nb_enfants_decedes")
    private Integer nbEnfantsDecedes;

    @Column(name = "causes_deces_enfants")
    private String causesDeces;

    // === Symptômes et signes ===
    @Column(name = "imc")
    private Double imc;

    @Column(name = "poids")
    private Double poids;

    @Column(name = "taille")
    private Double taille;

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

    @Column(name = "mutilations")
    private Boolean mutilations;

    @Column(name = "maltraitance")
    private Boolean maltraitance;

    @Column(name = "addictions_autres", columnDefinition = "TEXT")
    private String addictionsAutres;

    @Column(name = "drogues")
    private Boolean drogues;

    // === Examen clinique ===
    @Column(name = "touche_vaginal_perimetre")
    private Integer toucheVaginalPerimetre;

    @Column(name = "touche_vaginal_hauteur_uterine")
    private Integer toucheVaginalHauteurUterine;

    @Column(name = "position_foetus")
    private String positionFoetus;

    // === Observance médicamenteuse ===
    @Column(name = "observance_fer")
    private Boolean observanceFer;

    @Column(name = "observance_acide_folique")
    private Boolean observanceAcideFolique;

    // === Pathologies (CPDPN) ===
    @Column(name = "hypertension_systolique")
    private Integer hypertensionSystolique;

    @Column(name = "hypertension_diastolique")
    private Integer hypertensionDiastolique;

    @Column(name = "dreapanocytose")
    private Boolean drepanocytose;

    @Column(name = "antecedent_psychiatrique")
    private Boolean antecedentPsychiatrique;

    @Column(name = "antecedent_psychiatrique_desc", columnDefinition = "TEXT")
    private String antecedentPsychiatriqueDesc;

    // === Diabète ===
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

    // === Examens biologiques ===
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

    // === Vaccinations ===
    @Column(name = "vaccin_antitetanique")
    private String vaccinAntitetanique; // NON_RECU, EN_COURS, RAPPEL_A_FAIRE, A_JOUR

    @Column(name = "vaccin_antipalludique")
    private String vaccinAntipalludique;

    @Column(name = "vaccin_coqueluche")
    private String vaccinCoqueluche;

    @Column(name = "vaccins_additionnels", columnDefinition = "TEXT")
    private String vaccinsAdditionnels;

    // === Conclusion médecin ===
    @Column(name = "notes_medecin", columnDefinition = "TEXT")
    private String notesMedecin;

    @Column(name = "suivi_intensif_conseille")
    private Boolean suiviIntensifConseille;

    @Column(name = "suivi_intensif_precisions", columnDefinition = "TEXT")
    private String suiviIntensifPrecisions;

    @Column(name = "modifie_par_id", length = 30)
    private String modifieParId;

    @Column(name = "modifie_par_nom", length = 100)
    private String modifieParNom;

    // === Relations ===
    @OneToMany(mappedBy = "questionnaire", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<QuestionnaireAntecedentMedical> antecedentsMedicaux;

    @OneToMany(mappedBy = "questionnaire", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<QuestionnaireAntecedentObstetrique> antecedentsObstetrique;

    @OneToMany(mappedBy = "questionnaire", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<QuestionnaireTraitement> traitements;

    @Column(name = "traitements_a_prendre", columnDefinition = "TEXT")
    private String traitementsAPrendre;

    // Calculé dynamiquement à chaque sauvegarde — non persisté
    @Transient
    private String niveauRisqueCalcule;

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
