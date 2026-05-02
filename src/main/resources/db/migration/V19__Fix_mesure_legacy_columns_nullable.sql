-- Colonne "code" ajoutée par l'ancienne entité Mesure via ddl-auto=update.
-- L'entité actuelle dérive le code depuis la relation type_mesure (getter @JsonProperty).
-- On la rend nullable pour ne plus bloquer les INSERT.
DO $$
BEGIN
    IF EXISTS (
        SELECT 1 FROM information_schema.columns
        WHERE table_name = 'mesure' AND column_name = 'code' AND is_nullable = 'NO'
    ) THEN
        ALTER TABLE mesure ALTER COLUMN code DROP NOT NULL;
    END IF;
END $$;
