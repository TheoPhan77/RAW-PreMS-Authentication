package com.projetsante.authentication.config;
import com.projetsante.authentication.resources.CreateCompteResource;
import com.projetsante.authentication.services.AuthService;
import com.projetsante.authentication.dao.repositories.CompteUtilisateurRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {
    private final AuthService authService;
    private final CompteUtilisateurRepository compteRepository;
    @Override
    public void run(String... args) throws Exception {
        if (compteRepository.count() == 0) {
            System.out.println("====== INJECTION DES DONNEES DE TEST ======");
            CreateCompteResource medecin = new CreateCompteResource();
            medecin.setIdentifiant("medecin");
            medecin.setMotDePasse("password");
            medecin.setRole("MEDECIN_PRINCIPAL");
            medecin.setNomComplet("Dr. Principal");
            medecin.setProfession("Médecin Généraliste");
            authService.creerCompte(medecin);
            CreateCompteResource visiteur = new CreateCompteResource();
            visiteur.setIdentifiant("visiteur");
            visiteur.setMotDePasse("password");
            visiteur.setRole("MEDECIN_VISITEUR");
            visiteur.setNomComplet("Dr. Visiteur");
            visiteur.setProfession("Spécialiste");
            authService.creerCompte(visiteur);
            System.out.println("✓ Utilisateurs 'medecin' et 'visiteur' créés avec le mot de passe 'password'.");
            System.out.println("==========================================");
        }
    }
}
