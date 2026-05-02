package com.projetsante.authentication.services;

import com.projetsante.authentication.dao.repositories.CompteUtilisateurRepository;
import com.projetsante.authentication.dao.repositories.ProfessionnelSanteRepository;
import com.projetsante.authentication.entities.CompteUtilisateur;
import com.projetsante.authentication.entities.Personne;
import com.projetsante.authentication.entities.ProfessionnelSante;
import com.projetsante.authentication.resources.CreateCompteResource;
import com.projetsante.authentication.resources.LoginResource;
import com.projetsante.authentication.resources.TokenResource;
import com.projetsante.authentication.utils.JwtGenerator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.Date;
import java.util.UUID;

@Service
@Slf4j
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final PasswordEncoder passwordEncoder;
    private final CompteUtilisateurRepository compteRepository;
    private final ProfessionnelSanteRepository professionnelRepository;

    @Transactional
    public void creerCompte(CreateCompteResource resource) {
        CompteUtilisateur compte = new CompteUtilisateur();
        compte.setIdentifiant(resource.getIdentifiant());
        compte.setMotDePasseHash(passwordEncoder.encode(resource.getMotDePasse()));
        compte.setRole(resource.getRole());
        compte.setEstActif(true);
        compte = compteRepository.saveAndFlush(compte);

        Long idCompte = compteRepository.findIdCompteByIdentifiant(compte.getIdentifiant());
        if (idCompte == null) {
            throw new RuntimeException("id_compte non genere pour le compte " + compte.getIdentifiant());
        }

        Personne personne = new Personne();
        personne.setIdPersonne("MED" + UUID.randomUUID().toString().substring(0, 5).toUpperCase());
        personne.setNom(resource.getNomComplet());
        personne.setPrenom("");
        personne.setNomComplet(resource.getNomComplet());
        personne.setTypePersonne("PROFESSIONNEL_SANTE");
        personne.setDateNaissance(LocalDate.of(1980, 1, 1));
        personne.setSexe("M");

        ProfessionnelSante professionnel = new ProfessionnelSante();
        professionnel.setCompte(compte);
        professionnel.setPersonne(personne);
        professionnel.setIdCompte(idCompte);
        professionnel.setNomComplet(resource.getNomComplet());
        professionnel.setProfession(
                resource.getProfession() == null || resource.getProfession().isBlank()
                        ? "Medecin"
                        : resource.getProfession()
        );

        professionnelRepository.save(professionnel);
    }

    public TokenResource connecter(LoginResource loginResource) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginResource.getIdentifiant(), loginResource.getMotDePasse())
        );

        CompteUtilisateur compte = compteRepository.findByIdentifiant(authentication.getName())
                .orElseThrow(() -> new RuntimeException("Compte introuvable"));

        ProfessionnelSante professionnel = professionnelRepository.findByCompteIdentifiant(compte.getIdentifiant())
                .orElseThrow(() -> new RuntimeException("Professionnel introuvable"));

        String token = JwtGenerator.generateToken(
                authentication,
                compte.getIdentifiant(),
                compte.getRole(),
                professionnel.getIdPersonne()
        );

        return new TokenResource(token, new Date());
    }
}
