-- Données de démonstration MaternaCare
-- 5 patientes, 5 grossesses, ~20 visites réparties sur avril-juin 2026

-- =============================================================
-- PATIENTES
-- =============================================================

INSERT INTO personne (id_personne, nom_personne, nom, prenom, nom_complet, type_personne, id_sexe, date_naissance)
VALUES
  ('PAT00001', 'Aminata Diallo',   'Diallo',   'Aminata',   'Aminata Diallo',   'PATIENTE', 'F', '1995-03-15'),
  ('PAT00002', 'Fatou Coulibaly',  'Coulibaly', 'Fatou',    'Fatou Coulibaly',  'PATIENTE', 'F', '1990-07-22'),
  ('PAT00003', 'Mariam Touré',     'Touré',     'Mariam',   'Mariam Touré',     'PATIENTE', 'F', '1998-11-08'),
  ('PAT00004', 'Kadiatou Bah',     'Bah',       'Kadiatou', 'Kadiatou Bah',     'PATIENTE', 'F', '1993-05-30'),
  ('PAT00005', 'Oumou Traoré',     'Traoré',    'Oumou',    'Oumou Traoré',     'PATIENTE', 'F', '2000-01-12')
ON CONFLICT (id_personne) DO NOTHING;

INSERT INTO patiente (id_personne, groupe_sanguin, archivee)
VALUES
  ('PAT00001', 'A+',  false),
  ('PAT00002', 'O+',  false),
  ('PAT00003', 'B+',  false),
  ('PAT00004', 'AB-', false),
  ('PAT00005', 'O-',  false)
ON CONFLICT (id_personne) DO NOTHING;

-- =============================================================
-- GROSSESSES + VISITES (bloc PL/pgSQL pour récupérer les IDs)
-- =============================================================

DO $$
DECLARE
  g1 INT; g2 INT; g3 INT; g4 INT; g5 INT;
  prof_id  VARCHAR(8)  := NULL;
  prof_nom VARCHAR(100) := 'Dr. Médecin';
BEGIN
  -- Récupère l'ID du médecin connecté (compte 'medecin')
  SELECT ps.id_personne INTO prof_id
  FROM professionnel_sante ps WHERE ps.identifiant = 'medecin';

  -- ─── Aminata Diallo — 28 SA — risque MOYEN ───────────────────
  INSERT INTO grossesse (date_debut_grossesse, date_accouchement_prevue, id_niveau_risque_grossesse, id_personne)
  VALUES ('2025-10-01', '2026-07-08', 2, 'PAT00001')
  RETURNING id_grossesse INTO g1;

  -- ─── Fatou Coulibaly — 32 SA — risque HAUT ───────────────────
  INSERT INTO grossesse (date_debut_grossesse, date_accouchement_prevue, id_niveau_risque_grossesse, id_personne)
  VALUES ('2025-09-05', '2026-06-12', 3, 'PAT00002')
  RETURNING id_grossesse INTO g2;

  -- ─── Mariam Touré — 20 SA — risque BAS ───────────────────────
  INSERT INTO grossesse (date_debut_grossesse, date_accouchement_prevue, id_niveau_risque_grossesse, id_personne)
  VALUES ('2026-01-15', '2026-10-22', 1, 'PAT00003')
  RETURNING id_grossesse INTO g3;

  -- ─── Kadiatou Bah — 16 SA — risque BAS ──────────────────────
  INSERT INTO grossesse (date_debut_grossesse, date_accouchement_prevue, id_niveau_risque_grossesse, id_personne)
  VALUES ('2026-02-10', '2026-11-17', 1, 'PAT00004')
  RETURNING id_grossesse INTO g4;

  -- ─── Oumou Traoré — 12 SA — risque MOYEN ────────────────────
  INSERT INTO grossesse (date_debut_grossesse, date_accouchement_prevue, id_niveau_risque_grossesse, id_personne)
  VALUES ('2026-03-01', '2026-11-25', 2, 'PAT00005')
  RETURNING id_grossesse INTO g5;

  -- =============================================================
  -- VISITES
  -- =============================================================

  -- Colonnes : id_grossesse, id_personne_concernee, id_professionnel,
  --            id_type_consultation, id_statut_consultation, statut,
  --            date_consultation_prevue, titre, notes,
  --            cree_par_id, cree_par_nom

  -- ── Aminata Diallo (g1) ──────────────────────────────────────
  INSERT INTO consultation
    (id_grossesse, id_personne_concernee, id_professionnel, id_type_consultation, id_statut_consultation, statut, date_consultation_prevue, titre, notes, cree_par_id, cree_par_nom)
  VALUES
    (g1, 'PAT00001', prof_id, 1, 2, 'REALISE',   '2026-03-15 09:00', 'Consultation T1',              'Bonne évolution, TA 110/70, prise de poids normale.',           'medecin', prof_nom),
    (g1, 'PAT00001', prof_id, 1, 2, 'REALISE',   '2026-04-12 10:30', 'Consultation T2',              'HU 24 cm, bruits cardiaques fœtaux présents. RAS.',            'medecin', prof_nom),
    (g1, 'PAT00001', prof_id, 2, 2, 'REALISE',   '2026-05-03 08:00', 'Urgence — TA élevée',          'TA 145/92 à l''arrivée. Mise en observation, retour à 125/80. Repos prescrit.', 'medecin', prof_nom),
    (g1, 'PAT00001', prof_id, 1, 1, 'PROGRAMME', '2026-05-20 09:00', 'Suivi T2 — contrôle TA',       NULL,                                                           'medecin', prof_nom),
    (g1, 'PAT00001', prof_id, 1, 1, 'PROGRAMME', '2026-06-10 10:00', 'Échographie T3',               NULL,                                                           'medecin', prof_nom);

  -- ── Fatou Coulibaly (g2) ─────────────────────────────────────
  INSERT INTO consultation
    (id_grossesse, id_personne_concernee, id_professionnel, id_type_consultation, id_statut_consultation, statut, date_consultation_prevue, titre, notes, cree_par_id, cree_par_nom)
  VALUES
    (g2, 'PAT00002', prof_id, 1, 2, 'REALISE',   '2026-04-08 11:00', 'Suivi grossesse à risque',     'Drépanocytose confirmée. Surveillance rapprochée. TA 130/85.', 'medecin', prof_nom),
    (g2, 'PAT00002', prof_id, 2, 2, 'REALISE',   '2026-04-22 07:30', 'Urgence — crise douloureuse',  'Crise vaso-occlusive légère. Hydratation IV. Sortie après 4h.', 'medecin', prof_nom),
    (g2, 'PAT00002', prof_id, 1, 2, 'REALISE',   '2026-05-02 09:30', 'Consultation prénatale',       'HU 30 cm. Poids stable. Oedèmes modérés aux chevilles.',       'medecin', prof_nom),
    (g2, 'PAT00002', prof_id, 3, 1, 'PROGRAMME', '2026-05-15 10:00', 'Bilan T3',                     NULL,                                                           'medecin', prof_nom),
    (g2, 'PAT00002', prof_id, 1, 1, 'PROGRAMME', '2026-05-28 09:00', 'Pré-accouchement',             NULL,                                                           'medecin', prof_nom),
    (g2, 'PAT00002', prof_id, 1, 1, 'PROGRAMME', '2026-06-05 08:30', 'Dernière consultation avant terme', NULL,                                                      'medecin', prof_nom);

  -- ── Mariam Touré (g3) ────────────────────────────────────────
  INSERT INTO consultation
    (id_grossesse, id_personne_concernee, id_professionnel, id_type_consultation, id_statut_consultation, statut, date_consultation_prevue, titre, notes, cree_par_id, cree_par_nom)
  VALUES
    (g3, 'PAT00003', prof_id, 1, 2, 'REALISE',   '2026-04-18 14:00', 'Première consultation T2',     'Tout normal. Poids 62 kg. Hauteur utérine 18 cm.',             'medecin', prof_nom),
    (g3, 'PAT00003', prof_id, 1, 3, 'ANNULE',    '2026-05-02 09:00', 'Consultation annulée',         'Patiente indisponible.',                                       'medecin', prof_nom),
    (g3, 'PAT00003', prof_id, 1, 1, 'PROGRAMME', '2026-05-14 10:30', 'Consultation T2',              NULL,                                                           'medecin', prof_nom),
    (g3, 'PAT00003', prof_id, 3, 1, 'PROGRAMME', '2026-06-05 11:00', 'Suivi mensuel',                NULL,                                                           'medecin', prof_nom);

  -- ── Kadiatou Bah (g4) ────────────────────────────────────────
  INSERT INTO consultation
    (id_grossesse, id_personne_concernee, id_professionnel, id_type_consultation, id_statut_consultation, statut, date_consultation_prevue, titre, notes, cree_par_id, cree_par_nom)
  VALUES
    (g4, 'PAT00004', prof_id, 1, 2, 'REALISE',   '2026-04-25 09:00', 'Consultation T1',              'Première visite. TA 115/75. Nausées matinales signalées.',     'medecin', prof_nom),
    (g4, 'PAT00004', prof_id, 1, 1, 'PROGRAMME', '2026-05-09 11:00', 'Première consultation T2',     NULL,                                                           'medecin', prof_nom),
    (g4, 'PAT00004', prof_id, 1, 1, 'PROGRAMME', '2026-05-22 10:00', 'Échographie morphologique',    NULL,                                                           'medecin', prof_nom),
    (g4, 'PAT00004', prof_id, 3, 1, 'PROGRAMME', '2026-06-19 09:30', 'Suivi mensuel',                NULL,                                                           'medecin', prof_nom);

  -- ── Oumou Traoré (g5) ────────────────────────────────────────
  INSERT INTO consultation
    (id_grossesse, id_personne_concernee, id_professionnel, id_type_consultation, id_statut_consultation, statut, date_consultation_prevue, titre, notes, cree_par_id, cree_par_nom)
  VALUES
    (g5, 'PAT00005', prof_id, 1, 1, 'PROGRAMME', '2026-05-07 14:00', 'Première visite prénatale',    NULL,                                                           'medecin', prof_nom),
    (g5, 'PAT00005', prof_id, 1, 1, 'PROGRAMME', '2026-05-28 09:30', 'Suivi T1',                     NULL,                                                           'medecin', prof_nom),
    (g5, 'PAT00005', prof_id, 1, 1, 'PROGRAMME', '2026-06-25 10:00', 'Consultation T2',              NULL,                                                           'medecin', prof_nom);

END $$;
