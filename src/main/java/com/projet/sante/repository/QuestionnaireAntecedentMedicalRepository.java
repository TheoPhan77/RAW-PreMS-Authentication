package com.projet.sante.repository;

import com.projet.sante.entity.QuestionnaireAntecedentMedical;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface QuestionnaireAntecedentMedicalRepository extends JpaRepository<QuestionnaireAntecedentMedical, UUID> {
    List<QuestionnaireAntecedentMedical> findByQuestionnaireId(UUID questionnaireId);
    
    void deleteByQuestionnaireId(UUID questionnaireId);
}
