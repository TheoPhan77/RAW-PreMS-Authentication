-- =====================================================================
-- Données référentielles manquantes
-- =====================================================================

-- Niveaux de risque grossesse (BAS=1, MOYEN=2, HAUT=3)
INSERT INTO niveau_risque_grossesse (libelle_niveau_risque)
VALUES ('BAS'), ('MOYEN'), ('HAUT')
ON CONFLICT (libelle_niveau_risque) DO NOTHING;

-- Statuts de consultation
INSERT INTO statut_consultation (libelle_statut_consultation)
VALUES ('PROGRAMMEE'), ('REALISEE'), ('ANNULEE')
ON CONFLICT (libelle_statut_consultation) DO NOTHING;

-- Types de consultation
INSERT INTO type_consultation (libelle_type_consultation)
VALUES ('Consultation prénatale'), ('Urgence'), ('Suivi')
ON CONFLICT (libelle_type_consultation) DO NOTHING;

-- =====================================================================
-- La table consultation a des FK NOT NULL non gérées par l'entité Hibernate
-- (id_statut_consultation, id_personne_concernee) → on les rend nullable
-- L'entité gère ses propres colonnes (statut texte, id_personne, etc.)
-- =====================================================================
ALTER TABLE consultation ALTER COLUMN id_statut_consultation DROP NOT NULL;
ALTER TABLE consultation ALTER COLUMN id_personne_concernee DROP NOT NULL;
ALTER TABLE consultation ALTER COLUMN id_professionnel     DROP NOT NULL;
ALTER TABLE consultation ALTER COLUMN date_consultation_prevue DROP NOT NULL;

-- nom_personne dans personne est nullable (on utilise maintenant nom_complet via Hibernate)
-- s'assurer que id_sexe reste nullable (V9 l'a déjà fait)
