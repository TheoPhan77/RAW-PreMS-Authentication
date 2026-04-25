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
    private UUID patienteId;
    private LocalDateTime dateCreation;
    private LocalDateTime dateModification;
    private String statut; // BROUILLON, COMPLET, VALIDE

    // Informations démographiques
    private LocalDate dateAccouchementPrevue;
    private LocalDate dateAccouchementEffective;
    private String lieuResidence;
    private String personneTransport;

    // Âge et facteurs
    private Integer age;
    private Boolean ageRisque;

    // Antécédents
    private List<String> antecedentMedical;
    private List<String> antecedentObstetrique;
    private Boolean antecedentPsychiatrique;

    // Grossesse
    private Boolean grossesseMultiple;
    private Integer nombreGrossesses;
    private Boolean coupleStable;
    private Boolean grossesseDesire;

    // Mode de vie
    private String milieuVie;
    private Boolean allaitement;
    private Boolean alcool;

    // Symptômes et signes
    private Double imc;
    private String saignements;
    private Boolean fievre;
    private Double febriciteMesure;
    private String ecoulementLiquide;
    private Boolean depigmentationPeau;

    // Examen clinique
    private ExamenCliniqueDTo examenClinique;

    // Observations
    private Boolean observanceMedicaments;

    // Pathologies (CPPDN)
    private HypertensionDTO hypertensionArterielle;
    private Boolean dreapanocytose;

    // Diabète
    private DiabetePreexistantDTO diabetePreexistant;
    private DiabeteGestationelDTO diabeteGestationnel;

    // Examens biologiques
    private ExamenBiologiqueDTO bandelette;
    private ExamenBiologiqueDTO echographie;
    private ExamenBiologiqueDTO dosageBHCG;
    private ExamenBiologiqueDTO doseAgglutinines;

    private Boolean vih;
    private Boolean hepatite;
    private Boolean glycemie;

    // Groupes sanguins
    private String groupeSanguinMere;
    private String rhesusMere;
    private String groupeSanguinPere;
    private String rhesusPere;

    // Position fœtus
    private String positionFoetus;

    // Traitements et vaccinations
    private List<String> traitementsMedicaux;
    private String vaccinations;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ExamenCliniqueDTo {
        private Integer perimetre;
        private Integer hauteurUterine;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class HypertensionDTO {
        private Integer systolique;
        private Integer diastolique;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class DiabetePreexistantDTO {
        private Boolean present;
        private String jeun;
        private String post2h;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class DiabeteGestationelDTO {
        private Boolean present;
        private String description;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ExamenBiologiqueDTO {
        private Boolean present;
        private String observation;
    }
}
