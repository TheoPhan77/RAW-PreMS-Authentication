package com.projet.sante.dto;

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
public class QuestionnaireDTO {
    private UUID id;
    private String patienteId;      // VARCHAR(8) — lien patient-service
    private Long grossesseId;       // lien vers la grossesse
    private LocalDateTime dateCreation;
    private LocalDateTime dateModification;
    private String statut;          // BROUILLON, COMPLET, VALIDE

    // === Informations démographiques ===
    private LocalDate dateAccouchementPrevue;
    private LocalDate dateAccouchementEffective;
    private String lieuResidence;
    private String personneTransport;
    private String lieuPrevuAccouchement;
    private LocalDate dateDerniereRegles;
    private Integer semainesAmenorrhees;

    // === Âge et facteurs ===
    private Integer age;
    private Boolean ageRisque;

    // === Antécédents ===
    private List<String> antecedentMedical;     // HTA, Diabète, Drépanocytose, Paludisme...
    private List<String> antecedentObstetrique; // Césarienne, Fausse couche, Avortement...
    private Boolean antecedentPsychiatrique;
    private List<String> traitementsMedicaux;
    private String traitementsAPrendre;

    // === Grossesse ===
    private Boolean grossesseMultiple;
    private Integer nombreGrossesses;
    private Boolean coupleStable;
    private Boolean grossesseDesiree;

    // === Mode de vie ===
    private String milieuVie;
    private String allaitement;     // NATUREL, ARTIFICIEL, NON
    private Boolean alcool;
    private Boolean drogues;
    private Boolean mutilations;
    private Boolean maltraitance;
    private String addictionsAutres;

    // === Groupe sanguin ===
    private String groupeSanguinMere;
    private String rhesusMere;      // POSITIF, NEGATIF
    private String groupeSanguinPere;
    private String rhesusPere;

    // === Fraterie ===
    private Integer nbEnfantsTotal;
    private Integer nbEnfantsDecedes;
    private String causesDeces;

    // === Symptômes et mesures ===
    private Double imc;
    private Double poids;
    private Double taille;
    private String saignements;
    private Boolean fievre;
    private Double febriciteMesure;
    private String ecoulementLiquide;
    private Boolean depigmentationPeau;

    // === Examen clinique ===
    private ExamenCliniqueDTo examenClinique;
    private String positionFoetus;

    // === Observance médicamenteuse ===
    private Boolean observanceFer;
    private Boolean observanceAcideFolique;

    // === Pathologies CPDPN ===
    private HypertensionDTO hypertensionArterielle;
    private Boolean drepanocytose;
    private Boolean antecedentPsychiatriqueTraite;

    // === Diabète ===
    private DiabetePreexistantDTO diabetePreexistant;
    private DiabeteGestationelDTO diabeteGestationnel;

    // === Examens biologiques ===
    private ExamenBiologiqueDTO bandelette;
    private ExamenBiologiqueDTO echographie;
    private ExamenBiologiqueDTO dosageBHCG;
    private ExamenBiologiqueDTO doseAgglutinines;
    private Boolean vih;
    private Boolean hepatite;
    private Boolean glycemie;

    // === Vaccinations (individualisées) ===
    private String vaccinAntitetanique;   // NON_RECU, EN_COURS, RAPPEL_A_FAIRE, A_JOUR
    private String vaccinAntipalludique;
    private String vaccinCoqueluche;
    private String vaccinsAdditionnels;

    // === Conclusion médecin ===
    private String notesMedecin;
    private Boolean suiviIntensifConseille;
    private String suiviIntensifPrecisions;
    private String modifieParId;
    private String modifieParNom;

    // === Classes imbriquées ===
    @Data @NoArgsConstructor @AllArgsConstructor
    public static class ExamenCliniqueDTo {
        private Integer perimetre;
        private Integer hauteurUterine;
    }

    @Data @NoArgsConstructor @AllArgsConstructor
    public static class HypertensionDTO {
        private Integer systolique;
        private Integer diastolique;
    }

    @Data @NoArgsConstructor @AllArgsConstructor
    public static class DiabetePreexistantDTO {
        private Boolean present;
        private String jeun;
        private String post2h;
    }

    @Data @NoArgsConstructor @AllArgsConstructor
    public static class DiabeteGestationelDTO {
        private Boolean present;
        private String description;
    }

    @Data @NoArgsConstructor @AllArgsConstructor
    public static class ExamenBiologiqueDTO {
        private Boolean present;
        private String observation;
    }
}
