-- Rend nullable toutes les colonnes non-essentielles de la table patiente
-- Ces colonnes ont été créées NOT NULL par d'anciennes versions de l'entité Hibernate
-- L'entité actuelle ne mappe que : id_personne (PK), groupe_sanguin, numero_securite_sociale
DO $$
DECLARE
    col text;
BEGIN
    FOR col IN
        SELECT column_name
        FROM information_schema.columns
        WHERE table_schema = 'public'
          AND table_name   = 'patiente'
          AND column_name  <> 'id_personne'
          AND is_nullable  = 'NO'
    LOOP
        EXECUTE format('ALTER TABLE patiente ALTER COLUMN %I DROP NOT NULL', col);
        RAISE NOTICE 'patiente.% rendu nullable', col;
    END LOOP;
END $$;
