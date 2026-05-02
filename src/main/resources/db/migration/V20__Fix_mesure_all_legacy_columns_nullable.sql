-- Rend nullable toutes les colonnes legacy de la table mesure qui ne font pas
-- partie du mapping Hibernate actuel (id_mesure, id_type_mesure, id_consultation,
-- date_mesure, valeur_num, valeur_texte).
-- Cela couvre id_visite, code, unite, valeur, et toute autre colonne ajoutée
-- par d'anciennes versions de l'entité via ddl-auto=update.
DO $$
DECLARE
    r RECORD;
    colonnes_requises TEXT[] := ARRAY[
        'id_mesure', 'id_type_mesure', 'id_consultation',
        'date_mesure', 'valeur_num', 'valeur_texte'
    ];
BEGIN
    FOR r IN
        SELECT column_name
        FROM information_schema.columns
        WHERE table_name = 'mesure'
          AND is_nullable = 'NO'
          AND column_name != ALL(colonnes_requises)
    LOOP
        EXECUTE format('ALTER TABLE mesure ALTER COLUMN %I DROP NOT NULL', r.column_name);
    END LOOP;
END $$;
