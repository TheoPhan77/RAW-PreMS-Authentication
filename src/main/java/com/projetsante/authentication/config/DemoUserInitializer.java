package com.projetsante.authentication.config;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DemoUserInitializer implements ApplicationRunner {

    private final JdbcTemplate jdbc;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(ApplicationArguments args) {
        String hash = passwordEncoder.encode("password");

        // Upsert du compte (corrige le hash si déjà créé avec un mauvais hash)
        jdbc.update("""
            INSERT INTO compte_utilisateur (identifiant, mot_de_passe_hash, role, actif, est_actif)
            VALUES (?, ?, 'MEDECIN_VISITEUR', true, true)
            ON CONFLICT (identifiant) DO UPDATE SET mot_de_passe_hash = EXCLUDED.mot_de_passe_hash
            """, "demo", hash);

        Long idCompte = jdbc.queryForObject(
            "SELECT id_compte FROM compte_utilisateur WHERE identifiant = 'demo'",
            Long.class
        );

        jdbc.update("""
            INSERT INTO personne (id_personne, nom_personne, nom, prenom, nom_complet, type_personne)
            VALUES ('DEMO0001', 'Dr. Demo', 'Demo', 'Dr.', 'Dr. Demo', 'PROFESSIONNEL')
            ON CONFLICT (id_personne) DO NOTHING
            """);

        jdbc.update("""
            INSERT INTO professionnel_sante (id_personne, profession, identifiant, nom_complet, id_compte)
            VALUES ('DEMO0001', 'Médecin', 'demo', 'Dr. Demo', ?)
            ON CONFLICT (id_personne) DO NOTHING
            """, idCompte);
    }
}
