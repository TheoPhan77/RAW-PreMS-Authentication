package com.projetsante.authentication.services;

import com.projetsante.authentication.dao.repositories.CompteUtilisateurRepository;
import com.projetsante.authentication.dao.repositories.ProfessionnelSanteRepository;
import com.projetsante.authentication.entities.CompteUtilisateur;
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

import java.util.Date;

@Service
@Slf4j
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final PasswordEncoder passwordEncoder;
    private final CompteUtilisateurRepository compteRepository;
    private final ProfessionnelSanteRepository professionnelRepository;

    public void creerCompte(CreateCompteResource resource) {
        CompteUtilisateur compte = new CompteUtilisateur();
        compte.setIdentifiant(resource.getIdentifiant());
        compte.setMotDePasseHash(passwordEncoder.encode(resource.getMotDePasse()));
        compte.setRole(resource.getRole());
        compte.setEstActif(true);
        compte = compteRepository.save(compte);

        ProfessionnelSante professionnel = new ProfessionnelSante();
        professionnel.setCompte(compte);
        professionnel.setNomComplet(resource.getNomComplet());
        professionnel.setProfession(resource.getProfession());
        professionnelRepository.save(professionnel);
    }

    public TokenResource connecter(LoginResource loginResource) {
        log.info("Tentative de connexion : {}", loginResource.getIdentifiant());

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginResource.getIdentifiant(),
                        loginResource.getMotDePasse()
                )
        );

        CompteUtilisateur compte = compteRepository.findByIdentifiant(authentication.getName())
                .orElseThrow(() -> new RuntimeException("Compte introuvable"));

        // Récupère le professionnel lié au compte pour mettre son id dans le token
        ProfessionnelSante professionnel = professionnelRepository.findByCompteId(compte.getId())
                .orElseThrow(() -> new RuntimeException("Professionnel introuvable"));

        String token = JwtGenerator.generateToken(
                authentication,
                compte.getId(),
                compte.getRole(),
                professionnel.getId()   // ← nouveau paramètre
        );

        return new TokenResource(token, new Date());
    }
}
