-- Colonnes ajoutées par d'anciennes versions Hibernate (ddl-auto=update) — plus utilisées par l'entité Visite
-- L'entité utilise désormais date_consultation_prevue (V5), date_heure_debut est un vestige NOT NULL à rendre nullable
ALTER TABLE consultation ALTER COLUMN date_heure_debut DROP NOT NULL;
