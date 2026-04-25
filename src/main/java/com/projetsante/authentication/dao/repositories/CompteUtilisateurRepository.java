package com.projetsante.authentication.dao.repositories;

import com.projetsante.authentication.entities.CompteUtilisateur;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface CompteUtilisateurRepository extends JpaRepository<CompteUtilisateur, Long> {
    Optional<CompteUtilisateur> findByIdentifiant(String identifiant);
    boolean existsByIdentifiant(String identifiant);
}
