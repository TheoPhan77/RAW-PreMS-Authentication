package com.projet.sante.service;

import com.projet.sante.dto.QuestionnaireDTO;
import com.projet.sante.entity.*;
import com.projet.sante.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class QuestionnaireService {

    private final QuestionnaireRepository questionnaireRepository;
    public List<Questionnaire> getQuestionnairesByPatiente(String patienteId) {
        return questionnaireRepository.findByPatienteIdOrderByDateCreationDesc(patienteId);
    }

    public Questionnaire getQuestionnaireByGrossesse(Long grossesseId) {
        return questionnaireRepository.findFirstByGrossesseIdOrderByDateCreationDesc(grossesseId)
                .orElse(null);
    }

    public Questionnaire getDossierPatiente(String patienteId) {
        return questionnaireRepository
                .findFirstByPatienteIdAndGrossesseIdIsNullOrderByDateCreationDesc(patienteId)
                .orElse(null);
    }

    public Questionnaire sauvegarderQuestionnaire(String patienteId, Long grossesseId, QuestionnaireDTO dto) {
        Questionnaire q;
        if (dto.getId() != null) {
            q = questionnaireRepository.findById(dto.getId()).orElse(new Questionnaire());
        } else {
            q = questionnaireRepository
                    .findFirstByGrossesseIdOrderByDateCreationDesc(grossesseId)
                    .orElse(new Questionnaire());
        }

        q.setPatienteId(patienteId);
        q.setGrossesseId(grossesseId);
        if (q.getStatut() == null) q.setStatut(Questionnaire.Statut.BROUILLON);

        applyDTO(dto, q);
        if (dto.getAntecedentMedical() != null) {
            replaceAntecedentsMedicaux(q, dto.getAntecedentMedical());
        }
        if (dto.getAntecedentObstetrique() != null) {
            replaceAntecedentsObstetriques(q, dto.getAntecedentObstetrique());
        }
        if (dto.getTraitementsMedicaux() != null) {
            replaceTraitements(q, dto.getTraitementsMedicaux());
        }

        Questionnaire saved = questionnaireRepository.save(q);
        saved.setNiveauRisqueCalcule(calculerNiveauRisque(saved));
        return saved;
    }

    public Questionnaire sauvegarderDossierPatiente(String patienteId, QuestionnaireDTO dto) {
        Questionnaire q;
        if (dto.getId() != null) {
            q = questionnaireRepository.findById(dto.getId()).orElse(new Questionnaire());
        } else {
            q = questionnaireRepository
                    .findFirstByPatienteIdAndGrossesseIdIsNullOrderByDateCreationDesc(patienteId)
                    .orElse(new Questionnaire());
        }
        q.setPatienteId(patienteId);
        q.setGrossesseId(null);
        if (q.getStatut() == null) q.setStatut(Questionnaire.Statut.BROUILLON);
        applyDTO(dto, q);
        if (dto.getAntecedentMedical() != null) {
            replaceAntecedentsMedicaux(q, dto.getAntecedentMedical());
        }

        // AntÃ©cÃ©dents obstÃ©tricaux
        if (dto.getAntecedentObstetrique() != null) {
            replaceAntecedentsObstetriques(q, dto.getAntecedentObstetrique());
        }

        // Traitements
        if (dto.getTraitementsMedicaux() != null) {
            replaceTraitements(q, dto.getTraitementsMedicaux());
        }

        Questionnaire saved = questionnaireRepository.save(q);
        saved.setNiveauRisqueCalcule(calculerNiveauRisque(saved));
        return saved;
    }

    public Questionnaire mettreAJour(UUID id, QuestionnaireDTO dto) {
        Questionnaire q = questionnaireRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Questionnaire non trouvÃ© : " + id));
        applyDTO(dto, q);

        if (dto.getAntecedentMedical() != null) {
            replaceAntecedentsMedicaux(q, dto.getAntecedentMedical());
        }

        if (dto.getAntecedentObstetrique() != null) {
            replaceAntecedentsObstetriques(q, dto.getAntecedentObstetrique());
        }

        if (dto.getTraitementsMedicaux() != null) {
            replaceTraitements(q, dto.getTraitementsMedicaux());
        }

        Questionnaire saved = questionnaireRepository.save(q);
        saved.setNiveauRisqueCalcule(calculerNiveauRisque(saved));
        return saved;
    }

    public void validerQuestionnaire(UUID id) {
        Questionnaire q = questionnaireRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Questionnaire non trouvÃ©"));
        q.setStatut(Questionnaire.Statut.VALIDE);
        questionnaireRepository.save(q);
    }

    // Applique le DTO vers l'entitÃ© (tous champs)
    private void applyDTO(QuestionnaireDTO dto, Questionnaire q) {
        if (dto.getDateAccouchementPrevue() != null) q.setDateAccouchementPrevue(dto.getDateAccouchementPrevue());
        if (dto.getDateAccouchementEffective() != null) q.setDateAccouchementEffective(dto.getDateAccouchementEffective());
        if (dto.getLieuResidence() != null) q.setLieuResidence(dto.getLieuResidence());
        if (dto.getPersonneTransport() != null) q.setPersonneTransport(dto.getPersonneTransport());
        if (dto.getLieuPrevuAccouchement() != null) q.setLieuPrevuAccouchement(dto.getLieuPrevuAccouchement());
        if (dto.getDateDerniereRegles() != null) q.setDateDernierRegles(dto.getDateDerniereRegles());
        if (dto.getSemainesAmenorrhees() != null) q.setSemainesAmenorrhees(dto.getSemainesAmenorrhees());
        if (dto.getAge() != null) q.setAge(dto.getAge());
        if (dto.getAgeRisque() != null) q.setAgeRisque(dto.getAgeRisque());
        if (dto.getGrossesseMultiple() != null) q.setGrossesseMultiple(dto.getGrossesseMultiple());
        if (dto.getNombreGrossesses() != null) q.setNombreGrossesses(dto.getNombreGrossesses());
        if (dto.getCoupleStable() != null) q.setCoupleStable(dto.getCoupleStable());
        if (dto.getGrossesseDesiree() != null) q.setGrossesseDesiree(dto.getGrossesseDesiree());
        if (dto.getMilieuVie() != null) q.setMilieuVie(dto.getMilieuVie());
        if (dto.getAllaitement() != null) q.setAllaitement(dto.getAllaitement());
        if (dto.getAlcool() != null) q.setAlcool(dto.getAlcool());
        if (dto.getDrogues() != null) q.setDrogues(dto.getDrogues());
        if (dto.getMutilations() != null) q.setMutilations(dto.getMutilations());
        if (dto.getMaltraitance() != null) q.setMaltraitance(dto.getMaltraitance());
        if (dto.getAddictionsAutres() != null) q.setAddictionsAutres(dto.getAddictionsAutres());
        if (dto.getGroupeSanguinMere() != null) q.setGroupeSanguinMere(dto.getGroupeSanguinMere());
        if (dto.getRhesusMere() != null) q.setRhesusMere(dto.getRhesusMere());
        if (dto.getGroupeSanguinPere() != null) q.setGroupeSanguinPere(dto.getGroupeSanguinPere());
        if (dto.getRhesusPere() != null) q.setRhesusPere(dto.getRhesusPere());
        if (dto.getNbEnfantsTotal() != null) q.setNbEnfantsTotal(dto.getNbEnfantsTotal());
        if (dto.getNbEnfantsDecedes() != null) q.setNbEnfantsDecedes(dto.getNbEnfantsDecedes());
        if (dto.getCausesDeces() != null) q.setCausesDeces(dto.getCausesDeces());
        if (dto.getImc() != null) q.setImc(dto.getImc());
        if (dto.getPoids() != null) q.setPoids(dto.getPoids());
        if (dto.getTaille() != null) q.setTaille(dto.getTaille());
        if (dto.getSaignements() != null) q.setSaignements(dto.getSaignements());
        if (dto.getFievre() != null) q.setFievre(dto.getFievre());
        if (dto.getFebriciteMesure() != null) q.setFebriciteMesure(dto.getFebriciteMesure());
        if (dto.getEcoulementLiquide() != null) q.setEcoulementLiquide(dto.getEcoulementLiquide());
        if (dto.getDepigmentationPeau() != null) q.setDepigmentationPeau(dto.getDepigmentationPeau());
        if (dto.getTraitementsAPrendre() != null) q.setTraitementsAPrendre(dto.getTraitementsAPrendre());
        if (dto.getPositionFoetus() != null) q.setPositionFoetus(dto.getPositionFoetus());
        if (dto.getObservanceFer() != null) q.setObservanceFer(dto.getObservanceFer());
        if (dto.getObservanceAcideFolique() != null) q.setObservanceAcideFolique(dto.getObservanceAcideFolique());
        if (dto.getDrepanocytose() != null) q.setDrepanocytose(dto.getDrepanocytose());
        if (dto.getAntecedentPsychiatrique() != null) q.setAntecedentPsychiatrique(dto.getAntecedentPsychiatrique());
        if (dto.getVaccinAntitetanique() != null) q.setVaccinAntitetanique(dto.getVaccinAntitetanique());
        if (dto.getVaccinAntipalludique() != null) q.setVaccinAntipalludique(dto.getVaccinAntipalludique());
        if (dto.getVaccinCoqueluche() != null) q.setVaccinCoqueluche(dto.getVaccinCoqueluche());
        if (dto.getVaccinsAdditionnels() != null) q.setVaccinsAdditionnels(dto.getVaccinsAdditionnels());
        if (dto.getNotesMedecin() != null) q.setNotesMedecin(dto.getNotesMedecin());
        if (dto.getSuiviIntensifConseille() != null) q.setSuiviIntensifConseille(dto.getSuiviIntensifConseille());
        if (dto.getSuiviIntensifPrecisions() != null) q.setSuiviIntensifPrecisions(dto.getSuiviIntensifPrecisions());
        if (dto.getModifieParId() != null) q.setModifieParId(dto.getModifieParId());
        if (dto.getModifieParNom() != null) q.setModifieParNom(dto.getModifieParNom());

        if (dto.getExamenClinique() != null) {
            q.setToucheVaginalPerimetre(dto.getExamenClinique().getPerimetre());
            q.setToucheVaginalHauteurUterine(dto.getExamenClinique().getHauteurUterine());
        }
        if (dto.getHypertensionArterielle() != null) {
            q.setHypertensionSystolique(dto.getHypertensionArterielle().getSystolique());
            q.setHypertensionDiastolique(dto.getHypertensionArterielle().getDiastolique());
        }
        if (dto.getDiabetePreexistant() != null) {
            q.setDiabetePreexistant(dto.getDiabetePreexistant().getPresent());
            q.setDiabetePreexistantJeun(dto.getDiabetePreexistant().getJeun());
            q.setDiabetePreexistantPost2h(dto.getDiabetePreexistant().getPost2h());
        }
        if (dto.getDiabeteGestationnel() != null) {
            q.setDiabeteGestationnel(dto.getDiabeteGestationnel().getPresent());
            q.setDiabeteGestationelDescription(dto.getDiabeteGestationnel().getDescription());
        }
        if (dto.getBandelette() != null) {
            q.setBandelette(dto.getBandelette().getPresent());
            q.setBandelettObservation(dto.getBandelette().getObservation());
        }
        if (dto.getEchographie() != null) {
            q.setEchographie(dto.getEchographie().getPresent());
            q.setEchographieDescription(dto.getEchographie().getObservation());
        }
        if (dto.getDosageBHCG() != null) {
            q.setDosageBhcg(dto.getDosageBHCG().getPresent());
            q.setDosageBhcgObservation(dto.getDosageBHCG().getObservation());
        }
        if (dto.getDoseAgglutinines() != null) {
            q.setDoseAgglutinines(dto.getDoseAgglutinines().getPresent());
            q.setDoseAgglutininesObservation(dto.getDoseAgglutinines().getObservation());
        }
        if (dto.getVih() != null) q.setVih(dto.getVih());
        if (dto.getHepatite() != null) q.setHepatite(dto.getHepatite());
        if (dto.getGlycemie() != null) q.setGlycemie(dto.getGlycemie());
    }

    private void replaceAntecedentsMedicaux(Questionnaire q, List<String> values) {
        List<QuestionnaireAntecedentMedical> current = q.getAntecedentsMedicaux();
        if (current == null) {
            current = new ArrayList<>();
            q.setAntecedentsMedicaux(current);
        } else {
            current.clear();
        }
        for (String value : values) {
            if (value != null && !value.isBlank()) {
                current.add(new QuestionnaireAntecedentMedical(null, q, value));
            }
        }
    }

    private void replaceAntecedentsObstetriques(Questionnaire q, List<String> values) {
        List<QuestionnaireAntecedentObstetrique> current = q.getAntecedentsObstetrique();
        if (current == null) {
            current = new ArrayList<>();
            q.setAntecedentsObstetrique(current);
        } else {
            current.clear();
        }
        for (String value : values) {
            if (value != null && !value.isBlank()) {
                current.add(new QuestionnaireAntecedentObstetrique(null, q, value));
            }
        }
    }

    private void replaceTraitements(Questionnaire q, List<String> values) {
        List<QuestionnaireTraitement> current = q.getTraitements();
        if (current == null) {
            current = new ArrayList<>();
            q.setTraitements(current);
        } else {
            current.clear();
        }
        for (String value : values) {
            if (value != null && !value.isBlank()) {
                current.add(new QuestionnaireTraitement(null, q, value));
            }
        }
    }
    private String calculerNiveauRisque(Questionnaire q) {
        // HAUT : facteurs sÃ©vÃ¨res
        boolean haut =
            Boolean.TRUE.equals(q.getAgeRisque()) ||
            Boolean.TRUE.equals(q.getGrossesseMultiple()) ||
            Boolean.TRUE.equals(q.getDiabetePreexistant()) ||
            Boolean.TRUE.equals(q.getDiabeteGestationnel()) ||
            Boolean.TRUE.equals(q.getVih()) ||
            Boolean.TRUE.equals(q.getDrepanocytose()) ||
            Boolean.TRUE.equals(q.getSuiviIntensifConseille()) ||
            (q.getHypertensionSystolique() != null && q.getHypertensionSystolique() >= 140) ||
            (q.getHypertensionDiastolique() != null && q.getHypertensionDiastolique() >= 90) ||
            (q.getNbEnfantsDecedes() != null && q.getNbEnfantsDecedes() >= 2);

        if (haut) return "HAUT";

        // MOYEN : facteurs modÃ©rÃ©s
        boolean moyen =
            Boolean.TRUE.equals(q.getAntecedentPsychiatrique()) ||
            Boolean.TRUE.equals(q.getMutilations()) ||
            Boolean.TRUE.equals(q.getMaltraitance()) ||
            Boolean.TRUE.equals(q.getHepatite()) ||
            Boolean.TRUE.equals(q.getAlcool()) ||
            Boolean.TRUE.equals(q.getDrogues()) ||
            (q.getNbEnfantsDecedes() != null && q.getNbEnfantsDecedes() >= 1) ||
            (q.getNombreGrossesses() != null && q.getNombreGrossesses() >= 5);

        return moyen ? "MOYEN" : "BAS";
    }
}

