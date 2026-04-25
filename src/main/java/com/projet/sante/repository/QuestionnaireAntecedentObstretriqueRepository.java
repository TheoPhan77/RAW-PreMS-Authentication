package com.projet.sante.repository;

import com.projet.sante.entity.QuestionnaireAntecedentObstetrique;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface QuestionnaireAntecedentObstretriqueRepository extends JpaRepository<QuestionnaireAntecedentObstetrique, UUID> {
    List<QuestionnaireAntecedentObstetrique> findByQuestionnaireId(UUID questionnaireId);
    
    void deleteByQuestionnaireId(UUID questionnaireId);
}
