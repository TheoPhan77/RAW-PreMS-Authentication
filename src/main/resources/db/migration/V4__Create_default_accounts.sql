-- =============================================================
-- V4__Create_default_accounts.sql — Créer les comptes par défaut
-- =============================================================
-- Cette migration crée des comptes de test pour les médecins

-- Insérer les comptes médecins de test
-- Hash bcrypt pour le mot de passe "password123" : $2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcg7b3XeKeUxWdeS86E36P4/tzO
INSERT INTO compte_utilisateur (identifiant, mot_de_passe_hash, role, est_actif)
VALUES 
  ('eric', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcg7b3XeKeUxWdeS86E36P4/tzO', 'medecin', true),
  ('marie', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcg7b3XeKeUxWdeS86E36P4/tzO', 'sage_femme', true),
  ('jean', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcg7b3XeKeUxWdeS86E36P4/tzO', 'medecin', true)
ON CONFLICT (identifiant) DO NOTHING;

-- Insérer les professionnels de santé correspondants UNIQUEMENT s'ils n'existent pas déjà
INSERT INTO professionnel_sante (id_compte, nom_complet, profession)
SELECT c.id_compte, 
  CASE 
    WHEN c.identifiant = 'eric' THEN 'Eric Martin'
    WHEN c.identifiant = 'marie' THEN 'Marie Dupont'
    WHEN c.identifiant = 'jean' THEN 'Jean Moreau'
  END,
  CASE 
    WHEN c.identifiant = 'eric' THEN 'Médecin généraliste'
    WHEN c.identifiant = 'marie' THEN 'Sage-femme'
    WHEN c.identifiant = 'jean' THEN 'Médecin spécialiste'
  END
FROM compte_utilisateur c
WHERE c.identifiant IN ('eric', 'marie', 'jean')
  AND NOT EXISTS (SELECT 1 FROM professionnel_sante ps WHERE ps.id_compte = c.id_compte)
ON CONFLICT DO NOTHING;

-- Insérer les professionnels de santé correspondants
INSERT INTO professionnel_sante (id_compte, nom_complet, profession)
SELECT id_compte, 
  CASE 
    WHEN identifiant = 'eric' THEN 'Eric Martin'
    WHEN identifiant = 'marie' THEN 'Marie Dupont'
    WHEN identifiant = 'jean' THEN 'Jean Moreau'
  END,
  CASE 
    WHEN identifiant = 'eric' THEN 'Médecin généraliste'
    WHEN identifiant = 'marie' THEN 'Sage-femme'
    WHEN identifiant = 'jean' THEN 'Médecin spécialiste'
  END
FROM compte_utilisateur
WHERE identifiant IN ('eric', 'marie', 'jean')
  AND id_compte NOT IN (SELECT id_compte FROM professionnel_sante)
ON CONFLICT (id_compte) DO NOTHING;
