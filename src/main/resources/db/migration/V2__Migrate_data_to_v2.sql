-- =============================================================
-- V2__Migrate_data_to_v2.sql — Migrer les données vers V2
-- =============================================================
-- Deuxième migration: migre les données existantes vers les nouvelles tables

-- 1. Insérer les données de patiente dans la table personne
INSERT INTO personne (id_personne, nom_complet, sexe, date_naissance, date_deces, type_personne, telephone, notes)
SELECT id_patiente, nom_complet, NULL, date_naissance, NULL, 'patiente', telephone, NULL
FROM patiente
ON CONFLICT (id_personne) DO NOTHING;

-- 2. Insérer les données d'enfant dans la table personne (si la table enfant utilisait des UUIDs)
INSERT INTO personne (id_personne, nom_complet, sexe, date_naissance, date_deces, type_personne, telephone, notes)
SELECT id_enfant, NULL, sexe, date_naissance, NULL, 'enfant', NULL, notes
FROM enfant
ON CONFLICT (id_personne) DO NOTHING;

-- 3. Ajouter les types de mesures par défaut
INSERT INTO type_mesure (code, libelle, categorie, unite_defaut, valeur_min, valeur_max, type_valeur)
VALUES
  ('tension_sys',    'Tension systolique',   'vital', 'mmHg', 50, 250, 'num'),
  ('tension_dia',    'Tension diastolique',  'vital', 'mmHg', 30, 150, 'num'),
  ('pouls',          'Pouls',                'vital', 'bpm',  30, 220, 'num'),
  ('temperature',    'Temperature',          'vital', 'C',    30, 45,  'num'),
  ('urine_proteines','Proteines urinaires',  'urine', NULL,   NULL, NULL, 'texte'),
  ('poids',          'Poids',                'anthropo', 'kg', 1, 200, 'num'),
  ('taille',         'Taille',               'anthropo', 'cm', 30, 250, 'num'),
  ('POIDS',          'Poids',                'anthropo', 'kg', 1, 200, 'num'),
  ('TAILLE',         'Taille',               'anthropo', 'cm', 30, 250, 'num'),
  ('TENSION',        'Tension',              'vital', 'mmHg', 50, 250, 'texte'),
  ('FREQ_CARDIAQUE', 'Fréquence cardiaque',  'vital', 'bpm', 30, 220, 'num')
ON CONFLICT (code) DO NOTHING;

-- 4. Ajouter les maladies par défaut
INSERT INTO maladie (code_maladie, nom, mode_transmission, description)
VALUES
  ('drepanocytose', 'Drepanocytose', 'autosomal_rec', 'Maladie héréditaire autosomique récessive'),
  ('hemophilie',    'Hémophilie',    'X_linked',      'Maladie héréditaire liée au chromosome X'),
  ('thalassemie',   'Thalassémie',   'autosomal_rec', 'Maladie héréditaire autosomique récessive')
ON CONFLICT (code_maladie) DO NOTHING;

-- 5. Ajouter les rôles manquants aux comptes existants
UPDATE compte_utilisateur 
SET role = CASE 
  WHEN role = 'PRINCIPAL' THEN 'medecin'
  WHEN role = 'VISITEUR' THEN 'sage_femme'
  ELSE role
END
WHERE role IN ('PRINCIPAL', 'VISITEUR');
