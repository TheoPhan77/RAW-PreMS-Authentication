-- Colonnes legacy ajoutées par d'anciennes versions de l'entité Visite via ddl-auto=update.
-- L'entité utilise désormais les colonnes V5 (date_consultation_prevue, id_personne_concernee, notes).
-- On rend toutes les colonnes fantômes nullable pour éviter les violations de contrainte NOT NULL.
DO $$
BEGIN
    -- Ancien nom Hibernate pour id_personne_concernee
    IF EXISTS (
        SELECT 1 FROM information_schema.columns
        WHERE table_name = 'consultation' AND column_name = 'id_personne' AND is_nullable = 'NO'
    ) THEN
        ALTER TABLE consultation ALTER COLUMN id_personne DROP NOT NULL;
    END IF;

    -- Ancien nom Hibernate pour notes
    IF EXISTS (
        SELECT 1 FROM information_schema.columns
        WHERE table_name = 'consultation' AND column_name = 'resume_consultation' AND is_nullable = 'NO'
    ) THEN
        ALTER TABLE consultation ALTER COLUMN resume_consultation DROP NOT NULL;
    END IF;

    -- Ancien nom Hibernate pour id_statut_consultation
    IF EXISTS (
        SELECT 1 FROM information_schema.columns
        WHERE table_name = 'consultation' AND column_name = 'id_statut' AND is_nullable = 'NO'
    ) THEN
        ALTER TABLE consultation ALTER COLUMN id_statut DROP NOT NULL;
    END IF;

    -- Tout autre champ legacy NOT NULL éventuel
    IF EXISTS (
        SELECT 1 FROM information_schema.columns
        WHERE table_name = 'consultation' AND column_name = 'date_heure_fin' AND is_nullable = 'NO'
    ) THEN
        ALTER TABLE consultation ALTER COLUMN date_heure_fin DROP NOT NULL;
    END IF;
END $$;
