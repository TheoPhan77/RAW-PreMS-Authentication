-- Normalize account "active" flag across schema variants.
-- Some databases have "actif", others have "est_actif".

ALTER TABLE compte_utilisateur
ADD COLUMN IF NOT EXISTS est_actif BOOLEAN;

DO $$
BEGIN
    IF EXISTS (
        SELECT 1
        FROM information_schema.columns
        WHERE table_schema = 'public'
          AND table_name = 'compte_utilisateur'
          AND column_name = 'actif'
    ) THEN
        UPDATE compte_utilisateur
        SET est_actif = COALESCE(est_actif, actif, TRUE);
    ELSE
        UPDATE compte_utilisateur
        SET est_actif = COALESCE(est_actif, TRUE);
    END IF;
END $$;

ALTER TABLE compte_utilisateur
ALTER COLUMN est_actif SET DEFAULT TRUE;

ALTER TABLE compte_utilisateur
ALTER COLUMN est_actif SET NOT NULL;
