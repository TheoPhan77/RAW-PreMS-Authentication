package com.projetsante.authentication.dao.repositories;
import com.projetsante.authentication.entities.ProfessionnelSante;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface ProfessionnelSanteRepository extends JpaRepository<ProfessionnelSante, String> {
    Optional<ProfessionnelSante> findByCompteIdentifiant(String identifiant);
}
