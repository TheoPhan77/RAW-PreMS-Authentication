package com.projet.sante.repository;

import com.projet.sante.entity.Questionnaire;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface QuestionnaireRepository extends JpaRepository<Questionnaire, UUID> {
    List<Questionnaire> findByPatienteIdOrderByDateCreationDesc(UUID patienteId);
    
    Optional<Questionnaire> findByIdAndPatienteId(UUID id, UUID patienteId);
    
    List<Questionnaire> findByPatienteIdAndStatut(UUID patienteId, Questionnaire.Statut statut);
    
    Optional<Questionnaire> findFirstByPatienteIdOrderByDateCreationDesc(UUID patienteId);
}
