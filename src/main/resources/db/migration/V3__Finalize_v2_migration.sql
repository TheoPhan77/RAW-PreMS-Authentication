-- =============================================================
-- V3__Finalize_v2_migration.sql — Finaliser les FK vers V2 tables
-- =============================================================
-- Troisième migration: ajoute les colonnes finales et prépare les contraintes

-- 1. Modifier la table enfant pour supprimer les FK vers Grossesse et Patiente (si elles existaient)
-- et les remplacer par des colonnes idGrossesse et idMere

-- D'abord, créer les nouvelles colonnes si elles n'existent pas
ALTER TABLE enfant
ADD COLUMN IF NOT EXISTS id_mere VARCHAR(36),
ADD COLUMN IF NOT EXISTS id_grossesse BIGINT;

-- Remplir id_mere avec les données existantes (si la relation existe)
-- Cette étape dépend de votre schéma actuel
-- UPDATE enfant SET id_mere = (SELECT id_patiente FROM patiente LIMIT 1) WHERE id_mere IS NULL;

-- 2. Ajouter la FK vers type_mesure pour les mesures
-- Créer une nouvelle colonne pour la FK si elle n'existe pas
ALTER TABLE mesure
ADD COLUMN IF NOT EXISTS type_mesure_code VARCHAR(80);

-- Migrer les codes existants vers type_mesure
UPDATE mesure 
SET type_mesure_code = code 
WHERE type_mesure_code IS NULL AND code IS NOT NULL;

-- Si vous aviez des codes non-standard, les mapper ici
UPDATE mesure 
SET type_mesure_code = 'poids' 
WHERE code = 'POIDS' AND type_mesure_code IS NULL;

UPDATE mesure 
SET type_mesure_code = 'taille' 
WHERE code = 'TAILLE' AND type_mesure_code IS NULL;

UPDATE mesure 
SET type_mesure_code = 'TENSION' 
WHERE code = 'TENSION' AND type_mesure_code IS NULL;

UPDATE mesure 
SET type_mesure_code = 'FREQ_CARDIAQUE' 
WHERE code = 'FREQ_CARDIAQUE' AND type_mesure_code IS NULL;

-- Ajouter la FK vers type_mesure (optionnel si pas déjà présente)
-- ALTER TABLE mesure ADD CONSTRAINT fk_mesure_type_code FOREIGN KEY (type_mesure_code) REFERENCES type_mesure(code);

-- 3. Créer la table enfant avec les bonnes FKs si elle ne l'était pas
-- NOTE: Ceci ne s'exécute que si la table n'existe pas avec la bonne structure
-- Dans un cas réel, vous auriez besoin de recréer la table

-- 4. Créer les indices de performance pour la V2
CREATE INDEX IF NOT EXISTS idx_enfant_id_mere ON enfant(id_mere);
CREATE INDEX IF NOT EXISTS idx_enfant_id_grossesse ON enfant(id_grossesse);
CREATE INDEX IF NOT EXISTS idx_mesure_type_mesure ON mesure(type_mesure_code);

-- 5. Ajouter les index pour les colonnes id_zone dans patiente
CREATE INDEX IF NOT EXISTS idx_patiente_zone ON patiente(id_zone);

-- 6. Ajouter les FKs manquantes si elles n'existent pas
-- ALTER TABLE enfant ADD CONSTRAINT IF NOT EXISTS fk_enfant_mere FOREIGN KEY (id_mere) REFERENCES patiente(id_patiente);
-- ALTER TABLE enfant ADD CONSTRAINT IF NOT EXISTS fk_enfant_grossesse FOREIGN KEY (id_grossesse) REFERENCES grossesse(id_grossesse);
