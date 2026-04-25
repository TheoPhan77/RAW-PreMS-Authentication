package com.projet.sante.repository;

import com.projet.sante.entity.QuestionnaireTraitement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface QuestionnaireTraitementRepository extends JpaRepository<QuestionnaireTraitement, UUID> {
    List<QuestionnaireTraitement> findByQuestionnaireId(UUID questionnaireId);
    
    void deleteByQuestionnaireId(UUID questionnaireId);
}
