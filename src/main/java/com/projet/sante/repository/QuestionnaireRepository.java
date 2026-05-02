package com.projet.sante.repository;

import com.projet.sante.entity.Questionnaire;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface QuestionnaireRepository extends JpaRepository<Questionnaire, UUID> {
    List<Questionnaire> findByPatienteIdOrderByDateCreationDesc(String patienteId);
    Optional<Questionnaire> findFirstByPatienteIdOrderByDateCreationDesc(String patienteId);
    Optional<Questionnaire> findFirstByGrossesseIdOrderByDateCreationDesc(Long grossesseId);
    Optional<Questionnaire> findByIdAndPatienteId(UUID id, String patienteId);
    Optional<Questionnaire> findFirstByPatienteIdAndGrossesseIdIsNullOrderByDateCreationDesc(String patienteId);
}
