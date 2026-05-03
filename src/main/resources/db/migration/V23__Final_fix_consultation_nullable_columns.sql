-- FAILSAFE: Ensure all legacy Hibernate columns in consultation are nullable
-- This fixes the production issue where date_heure_debut, id_personne, etc. are still NOT NULL

-- Check and fix date_heure_debut (old Hibernate name for date_consultation_prevue)
DO $$
BEGIN
    IF EXISTS (
        SELECT 1 FROM information_schema.columns
        WHERE table_name = 'consultation' 
          AND column_name = 'date_heure_debut'
          AND is_nullable = 'NO'
    ) THEN
        ALTER TABLE consultation ALTER COLUMN date_heure_debut DROP NOT NULL;
        RAISE NOTICE 'Fixed: consultation.date_heure_debut is now nullable';
    END IF;
END $$;

-- Check and fix id_personne (old Hibernate name for id_personne_concernee)
DO $$
BEGIN
    IF EXISTS (
        SELECT 1 FROM information_schema.columns
        WHERE table_name = 'consultation' 
          AND column_name = 'id_personne'
          AND is_nullable = 'NO'
    ) THEN
        ALTER TABLE consultation ALTER COLUMN id_personne DROP NOT NULL;
        RAISE NOTICE 'Fixed: consultation.id_personne is now nullable';
    END IF;
END $$;

-- Check and fix resume_consultation (old Hibernate name for notes)
DO $$
BEGIN
    IF EXISTS (
        SELECT 1 FROM information_schema.columns
        WHERE table_name = 'consultation' 
          AND column_name = 'resume_consultation'
          AND is_nullable = 'NO'
    ) THEN
        ALTER TABLE consultation ALTER COLUMN resume_consultation DROP NOT NULL;
        RAISE NOTICE 'Fixed: consultation.resume_consultation is now nullable';
    END IF;
END $$;

-- Check and fix id_statut (old Hibernate name for id_statut_consultation)
DO $$
BEGIN
    IF EXISTS (
        SELECT 1 FROM information_schema.columns
        WHERE table_name = 'consultation' 
          AND column_name = 'id_statut'
          AND is_nullable = 'NO'
    ) THEN
        ALTER TABLE consultation ALTER COLUMN id_statut DROP NOT NULL;
        RAISE NOTICE 'Fixed: consultation.id_statut is now nullable';
    END IF;
END $$;

-- Check and fix date_heure_fin (optional field)
DO $$
BEGIN
    IF EXISTS (
        SELECT 1 FROM information_schema.columns
        WHERE table_name = 'consultation' 
          AND column_name = 'date_heure_fin'
          AND is_nullable = 'NO'
    ) THEN
        ALTER TABLE consultation ALTER COLUMN date_heure_fin DROP NOT NULL;
        RAISE NOTICE 'Fixed: consultation.date_heure_fin is now nullable';
    END IF;
END $$;
