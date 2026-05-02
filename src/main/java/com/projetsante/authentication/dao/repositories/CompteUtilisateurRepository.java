package com.projetsante.authentication.dao.repositories;
import com.projetsante.authentication.entities.CompteUtilisateur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.Optional;
public interface CompteUtilisateurRepository extends JpaRepository<CompteUtilisateur, String> {
    Optional<CompteUtilisateur> findByIdentifiant(String identifiant);
    @Query(value = "SELECT id_compte FROM compte_utilisateur WHERE identifiant = :identifiant", nativeQuery = true)
    Long findIdCompteByIdentifiant(@Param("identifiant") String identifiant);
}
