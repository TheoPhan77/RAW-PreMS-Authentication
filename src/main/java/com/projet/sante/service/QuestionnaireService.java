package com.projet.sante.service;

import com.projet.sante.dto.QuestionnaireDTO;
import com.projet.sante.entity.*;
import com.projet.sante.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class QuestionnaireService {
    private final QuestionnaireRepository questionnaireRepository;
    private final QuestionnaireAntecedentMedicalRepository antecedentMedicalRepository;
    private final QuestionnaireAntecedentObstretriqueRepository antecedentObstretriqueRepository;
    private final QuestionnaireTraitementRepository traitementRepository;

    /**
     * Créer un nouveau questionnaire pour une patiente
     */
    public QuestionnaireDTO creerQuestionnaire(UUID patienteId) {
        Questionnaire questionnaire = new Questionnaire();
        questionnaire.setPatienteId(patienteId);
        questionnaire.setStatut(Questionnaire.Statut.BROUILLON);

        Questionnaire saved = questionnaireRepository.save(questionnaire);
        return entityToDTO(saved);
    }

    /**
     * Récupérer un questionnaire par son ID
     */
    public QuestionnaireDTO getQuestionnaire(UUID id) {
        Questionnaire questionnaire = questionnaireRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Questionnaire non trouvé"));
        return entityToDTO(questionnaire);
    }

    /**
     * Récupérer tous les questionnaires d'une patiente
     */
    public List<QuestionnaireDTO> getQuestionnairesByPatiente(UUID patienteId) {
        List<Questionnaire> questionnaires = questionnaireRepository.findByPatienteIdOrderByDateCreationDesc(patienteId);
        return questionnaires.stream().map(this::entityToDTO).collect(Collectors.toList());
    }

    /**
     * Récupérer le questionnaire actif (le plus récent) d'une patiente
     */
    public QuestionnaireDTO getQuestionnaireActif(UUID patienteId) {
        Questionnaire questionnaire = questionnaireRepository.findFirstByPatienteIdOrderByDateCreationDesc(patienteId)
                .orElseThrow(() -> new RuntimeException("Aucun questionnaire trouvé pour cette patiente"));
        return entityToDTO(questionnaire);
    }

    /**
     * Sauvegarder/mettre à jour un questionnaire
     */
    public QuestionnaireDTO sauvegarderQuestionnaire(UUID patienteId, QuestionnaireDTO dto) {
        Questionnaire questionnaire;

        if (dto.getId() != null) {
            questionnaire = questionnaireRepository.findByIdAndPatienteId(dto.getId(), patienteId)
                    .orElseThrow(() -> new RuntimeException("Questionnaire non trouvé"));
        } else {
            questionnaire = new Questionnaire();
            questionnaire.setPatienteId(patienteId);
            questionnaire.setStatut(Questionnaire.Statut.BROUILLON);
        }

        // Mettre à jour les champs
        dtoToEntity(dto, questionnaire);

        // Mettre à jour les antécédents
        if (dto.getAntecedentMedical() != null) {
            antecedentMedicalRepository.deleteByQuestionnaireId(questionnaire.getId());
            if (!dto.getAntecedentMedical().isEmpty()) {
                List<QuestionnaireAntecedentMedical> antecedents = dto.getAntecedentMedical().stream()
                        .map(a -> new QuestionnaireAntecedentMedical(null, questionnaire, a))
                        .collect(Collectors.toList());
                antecedentMedicalRepository.saveAll(antecedents);
            }
        }

        if (dto.getAntecedentObstetrique() != null) {
            antecedentObstretriqueRepository.deleteByQuestionnaireId(questionnaire.getId());
            if (!dto.getAntecedentObstetrique().isEmpty()) {
                List<QuestionnaireAntecedentObstetrique> antecedents = dto.getAntecedentObstetrique().stream()
                        .map(a -> new QuestionnaireAntecedentObstetrique(null, questionnaire, a))
                        .collect(Collectors.toList());
                antecedentObstretriqueRepository.saveAll(antecedents);
            }
        }

        if (dto.getTraitementsMedicaux() != null) {
            traitementRepository.deleteByQuestionnaireId(questionnaire.getId());
            if (!dto.getTraitementsMedicaux().isEmpty()) {
                List<QuestionnaireTraitement> traitements = dto.getTraitementsMedicaux().stream()
                        .map(t -> new QuestionnaireTraitement(null, questionnaire, t))
                        .collect(Collectors.toList());
                traitementRepository.saveAll(traitements);
            }
        }

        Questionnaire saved = questionnaireRepository.save(questionnaire);
        return entityToDTO(saved);
    }

    /**
     * Valider un questionnaire
     */
    public QuestionnaireDTO validerQuestionnaire(UUID id) {
        Questionnaire questionnaire = questionnaireRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Questionnaire non trouvé"));

        questionnaire.setStatut(Questionnaire.Statut.VALIDE);
        Questionnaire saved = questionnaireRepository.save(questionnaire);
        return entityToDTO(saved);
    }

    /**
     * Supprimer un questionnaire
     */
    public void supprimerQuestionnaire(UUID id) {
        Questionnaire questionnaire = questionnaireRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Questionnaire non trouvé"));

        // Les suppressions en cascade vont nettoyer les antécédents et traitements
        questionnaireRepository.delete(questionnaire);
    }

    /**
     * Cloner un questionnaire
     */
    public QuestionnaireDTO clonerQuestionnaire(UUID id) {
        Questionnaire original = questionnaireRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Questionnaire non trouvé"));

        Questionnaire clone = new Questionnaire();
        clone.setPatienteId(original.getPatienteId());
        clone.setStatut(Questionnaire.Statut.BROUILLON);

        // Copier tous les champs
        clone.setDateAccouchementPrevue(original.getDateAccouchementPrevue());
        clone.setDateAccouchementEffective(original.getDateAccouchementEffective());
        clone.setLieuResidence(original.getLieuResidence());
        clone.setPersonneTransport(original.getPersonneTransport());
        clone.setAge(original.getAge());
        clone.setAgeRisque(original.getAgeRisque());
        clone.setGrossesseMultiple(original.getGrossesseMultiple());
        clone.setNombreGrossesses(original.getNombreGrossesses());
        clone.setCoupleStable(original.getCoupleStable());
        clone.setGrossesseDesire(original.getGrossesseDesire());
        clone.setMilieuVie(original.getMilieuVie());
        clone.setAllaitement(original.getAllaitement());
        clone.setAlcool(original.getAlcool());
        clone.setImc(original.getImc());
        clone.setSaignements(original.getSaignements());
        clone.setFievre(original.getFievre());
        clone.setFebriciteMesure(original.getFebriciteMesure());
        clone.setEcoulementLiquide(original.getEcoulementLiquide());
        clone.setDepigmentationPeau(original.getDepigmentationPeau());
        clone.setToucheVaginalPerimetre(original.getToucheVaginalPerimetre());
        clone.setToucheVaginalHauteurUterine(original.getToucheVaginalHauteurUterine());
        clone.setObservanceMedicaments(original.getObservanceMedicaments());
        clone.setHypertensionSystolique(original.getHypertensionSystolique());
        clone.setHypertensionDiastolique(original.getHypertensionDiastolique());
        clone.setDreapanocytose(original.getDreapanocytose());
        clone.setDiabetePreexistant(original.getDiabetePreexistant());
        clone.setDiabetePreexistantJeun(original.getDiabetePreexistantJeun());
        clone.setDiabetePreexistantPost2h(original.getDiabetePreexistantPost2h());
        clone.setDiabeteGestationnel(original.getDiabeteGestationnel());
        clone.setDiabeteGestationelDescription(original.getDiabeteGestationelDescription());
        clone.setBandelette(original.getBandelette());
        clone.setBandelettObservation(original.getBandelettObservation());
        clone.setEchographie(original.getEchographie());
        clone.setEchographieDescription(original.getEchographieDescription());
        clone.setDosageBhcg(original.getDosageBhcg());
        clone.setDosageBhcgObservation(original.getDosageBhcgObservation());
        clone.setDoseAgglutinines(original.getDoseAgglutinines());
        clone.setDoseAgglutininesObservation(original.getDoseAgglutininesObservation());
        clone.setVih(original.getVih());
        clone.setHepatite(original.getHepatite());
        clone.setGlycemie(original.getGlycemie());
        clone.setGroupeSanguinMere(original.getGroupeSanguinMere());
        clone.setRhesusMere(original.getRhesusMere());
        clone.setGroupeSanguinPere(original.getGroupeSanguinPere());
        clone.setRhesusPere(original.getRhesusPere());
        clone.setPositionFoetus(original.getPositionFoetus());
        clone.setVaccinations(original.getVaccinations());
        clone.setAntecedentPsychiatrique(original.getAntecedentPsychiatrique());

        Questionnaire saved = questionnaireRepository.save(clone);
        return entityToDTO(saved);
    }

    // Conversion Entity -> DTO
    private QuestionnaireDTO entityToDTO(Questionnaire entity) {
        QuestionnaireDTO dto = new QuestionnaireDTO();
        dto.setId(entity.getId());
        dto.setPatienteId(entity.getPatienteId());
        dto.setDateCreation(entity.getDateCreation());
        dto.setDateModification(entity.getDateModification());
        dto.setStatut(entity.getStatut().toString());

        dto.setDateAccouchementPrevue(entity.getDateAccouchementPrevue());
        dto.setDateAccouchementEffective(entity.getDateAccouchementEffective());
        dto.setLieuResidence(entity.getLieuResidence());
        dto.setPersonneTransport(entity.getPersonneTransport());
        dto.setAge(entity.getAge());
        dto.setAgeRisque(entity.getAgeRisque());

        // Antécédents
        if (entity.getAntecedentsMedicaux() != null) {
            dto.setAntecedentMedical(entity.getAntecedentsMedicaux().stream()
                    .map(QuestionnaireAntecedentMedical::getAntecedent)
                    .collect(Collectors.toList()));
        }
        if (entity.getAntecedentsObstetrique() != null) {
            dto.setAntecedentObstetrique(entity.getAntecedentsObstetrique().stream()
                    .map(QuestionnaireAntecedentObstetrique::getAntecedent)
                    .collect(Collectors.toList()));
        }
        dto.setAntecedentPsychiatrique(entity.getAntecedentPsychiatrique());

        dto.setGrossesseMultiple(entity.getGrossesseMultiple());
        dto.setNombreGrossesses(entity.getNombreGrossesses());
        dto.setCoupleStable(entity.getCoupleStable());
        dto.setGrossesseDesire(entity.getGrossesseDesire());

        dto.setMilieuVie(entity.getMilieuVie());
        dto.setAllaitement(entity.getAllaitement());
        dto.setAlcool(entity.getAlcool());

        dto.setImc(entity.getImc());
        dto.setSaignements(entity.getSaignements());
        dto.setFievre(entity.getFievre());
        dto.setFebriciteMesure(entity.getFebriciteMesure());
        dto.setEcoulementLiquide(entity.getEcoulementLiquide());
        dto.setDepigmentationPeau(entity.getDepigmentationPeau());

        if (entity.getToucheVaginalPerimetre() != null || entity.getToucheVaginalHauteurUterine() != null) {
            dto.setExamenClinique(new QuestionnaireDTO.ExamenCliniqueDTo(
                    entity.getToucheVaginalPerimetre(),
                    entity.getToucheVaginalHauteurUterine()
            ));
        }

        dto.setObservanceMedicaments(entity.getObservanceMedicaments());

        if (entity.getHypertensionSystolique() != null || entity.getHypertensionDiastolique() != null) {
            dto.setHypertensionArterielle(new QuestionnaireDTO.HypertensionDTO(
                    entity.getHypertensionSystolique(),
                    entity.getHypertensionDiastolique()
            ));
        }
        dto.setDreapanocytose(entity.getDreapanocytose());

        if (entity.getDiabetePreexistant() != null && entity.getDiabetePreexistant()) {
            dto.setDiabetePreexistant(new QuestionnaireDTO.DiabetePreexistantDTO(
                    true,
                    entity.getDiabetePreexistantJeun(),
                    entity.getDiabetePreexistantPost2h()
            ));
        }

        if (entity.getDiabeteGestationnel() != null && entity.getDiabeteGestationnel()) {
            dto.setDiabeteGestationnel(new QuestionnaireDTO.DiabeteGestationelDTO(
                    true,
                    entity.getDiabeteGestationelDescription()
            ));
        }

        if (entity.getBandelette() != null && entity.getBandelette()) {
            dto.setBandelette(new QuestionnaireDTO.ExamenBiologiqueDTO(true, entity.getBandelettObservation()));
        }

        if (entity.getEchographie() != null && entity.getEchographie()) {
            dto.setEchographie(new QuestionnaireDTO.ExamenBiologiqueDTO(true, entity.getEchographieDescription()));
        }

        if (entity.getDosageBhcg() != null && entity.getDosageBhcg()) {
            dto.setDosageBHCG(new QuestionnaireDTO.ExamenBiologiqueDTO(true, entity.getDosageBhcgObservation()));
        }

        if (entity.getDoseAgglutinines() != null && entity.getDoseAgglutinines()) {
            dto.setDoseAgglutinines(new QuestionnaireDTO.ExamenBiologiqueDTO(true, entity.getDoseAgglutininesObservation()));
        }

        dto.setVih(entity.getVih());
        dto.setHepatite(entity.getHepatite());
        dto.setGlycemie(entity.getGlycemie());

        dto.setGroupeSanguinMere(entity.getGroupeSanguinMere());
        dto.setRhesusMere(entity.getRhesusMere());
        dto.setGroupeSanguinPere(entity.getGroupeSanguinPere());
        dto.setRhesusPere(entity.getRhesusPere());

        dto.setPositionFoetus(entity.getPositionFoetus());

        if (entity.getTraitements() != null) {
            dto.setTraitementsMedicaux(entity.getTraitements().stream()
                    .map(QuestionnaireTraitement::getTraitement)
                    .collect(Collectors.toList()));
        }

        dto.setVaccinations(entity.getVaccinations());

        return dto;
    }

    // Conversion DTO -> Entity
    private void dtoToEntity(QuestionnaireDTO dto, Questionnaire entity) {
        entity.setDateAccouchementPrevue(dto.getDateAccouchementPrevue());
        entity.setDateAccouchementEffective(dto.getDateAccouchementEffective());
        entity.setLieuResidence(dto.getLieuResidence());
        entity.setPersonneTransport(dto.getPersonneTransport());
        entity.setAge(dto.getAge());
        entity.setAgeRisque(dto.getAgeRisque());
        entity.setGrossesseMultiple(dto.getGrossesseMultiple());
        entity.setNombreGrossesses(dto.getNombreGrossesses());
        entity.setCoupleStable(dto.getCoupleStable());
        entity.setGrossesseDesire(dto.getGrossesseDesire());
        entity.setMilieuVie(dto.getMilieuVie());
        entity.setAllaitement(dto.getAllaitement());
        entity.setAlcool(dto.getAlcool());
        entity.setImc(dto.getImc());
        entity.setSaignements(dto.getSaignements());
        entity.setFievre(dto.getFievre());
        entity.setFebriciteMesure(dto.getFebriciteMesure());
        entity.setEcoulementLiquide(dto.getEcoulementLiquide());
        entity.setDepigmentationPeau(dto.getDepigmentationPeau());
        entity.setAntecedentPsychiatrique(dto.getAntecedentPsychiatrique());

        if (dto.getExamenClinique() != null) {
            entity.setToucheVaginalPerimetre(dto.getExamenClinique().getPerimetre());
            entity.setToucheVaginalHauteurUterine(dto.getExamenClinique().getHauteurUterine());
        }

        entity.setObservanceMedicaments(dto.getObservanceMedicaments());

        if (dto.getHypertensionArterielle() != null) {
            entity.setHypertensionSystolique(dto.getHypertensionArterielle().getSystolique());
            entity.setHypertensionDiastolique(dto.getHypertensionArterielle().getDiastolique());
        }

        entity.setDreapanocytose(dto.getDreapanocytose());

        if (dto.getDiabetePreexistant() != null) {
            entity.setDiabetePreexistant(dto.getDiabetePreexistant().getPresent());
            if (dto.getDiabetePreexistant().getPresent() != null && dto.getDiabetePreexistant().getPresent()) {
                entity.setDiabetePreexistantJeun(dto.getDiabetePreexistant().getJeun());
                entity.setDiabetePreexistantPost2h(dto.getDiabetePreexistant().getPost2h());
            }
        }

        if (dto.getDiabeteGestationnel() != null) {
            entity.setDiabeteGestationnel(dto.getDiabeteGestationnel().getPresent());
            if (dto.getDiabeteGestationnel().getPresent() != null && dto.getDiabeteGestationnel().getPresent()) {
                entity.setDiabeteGestationelDescription(dto.getDiabeteGestationnel().getDescription());
            }
        }

        if (dto.getBandelette() != null) {
            entity.setBandelette(dto.getBandelette().getPresent());
            entity.setBandelettObservation(dto.getBandelette().getObservation());
        }

        if (dto.getEchographie() != null) {
            entity.setEchographie(dto.getEchographie().getPresent());
            entity.setEchographieDescription(dto.getEchographie().getObservation());
        }

        if (dto.getDosageBHCG() != null) {
            entity.setDosageBhcg(dto.getDosageBHCG().getPresent());
            entity.setDosageBhcgObservation(dto.getDosageBHCG().getObservation());
        }

        if (dto.getDoseAgglutinines() != null) {
            entity.setDoseAgglutinines(dto.getDoseAgglutinines().getPresent());
            entity.setDoseAgglutininesObservation(dto.getDoseAgglutinines().getObservation());
        }

        entity.setVih(dto.getVih());
        entity.setHepatite(dto.getHepatite());
        entity.setGlycemie(dto.getGlycemie());

        entity.setGroupeSanguinMere(dto.getGroupeSanguinMere());
        entity.setRhesusMere(dto.getRhesusMere());
        entity.setGroupeSanguinPere(dto.getGroupeSanguinPere());
        entity.setRhesusPere(dto.getRhesusPere());

        entity.setPositionFoetus(dto.getPositionFoetus());
        entity.setVaccinations(dto.getVaccinations());
    }
}
