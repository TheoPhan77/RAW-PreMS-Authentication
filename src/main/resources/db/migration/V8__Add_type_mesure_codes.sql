-- Ajout d'un code technique sur type_mesure (utilisé par le frontend Angular)
ALTER TABLE type_mesure ADD COLUMN IF NOT EXISTS code VARCHAR(30);

-- Insertion des types de mesures utilisés par le frontend
INSERT INTO type_mesure (libelle_type_mesure, code) VALUES
  ('Poids',               'POIDS'),
  ('Taille',              'TAILLE'),
  ('Tension artérielle',  'TENSION'),
  ('Fréquence cardiaque', 'FREQ_CARDIAQUE')
ON CONFLICT (libelle_type_mesure) DO NOTHING;
