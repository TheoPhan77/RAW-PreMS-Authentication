ALTER TABLE consultation ADD COLUMN IF NOT EXISTS cree_le TIMESTAMP;
ALTER TABLE consultation ADD COLUMN IF NOT EXISTS modifie_le TIMESTAMP;

-- Backfill : les visites existantes reçoivent la date actuelle comme valeur par défaut
UPDATE consultation SET cree_le = NOW(), modifie_le = NOW() WHERE cree_le IS NULL;
