-- Compte démonstration (identifiant: demo / mot de passe: password)
-- Hash BCrypt strength=10 de "password"

INSERT INTO compte_utilisateur (identifiant, mot_de_passe_hash, role, actif, est_actif)
VALUES ('demo', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'MEDECIN_VISITEUR', true, true)
ON CONFLICT (identifiant) DO NOTHING;

INSERT INTO personne (id_personne, nom_personne, nom, prenom, nom_complet, type_personne)
VALUES ('DEMO0001', 'Dr. Démonstration', 'Démonstration', 'Dr.', 'Dr. Démonstration', 'PROFESSIONNEL')
ON CONFLICT (id_personne) DO NOTHING;

INSERT INTO professionnel_sante (id_personne, profession, identifiant, nom_complet)
VALUES ('DEMO0001', 'Médecin', 'demo', 'Dr. Démonstration')
ON CONFLICT (id_personne) DO NOTHING;
