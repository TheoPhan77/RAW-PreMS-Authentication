-- Insertion des unités
INSERT INTO unite (id_unite, libelle_unite)
VALUES 
  ('mmHg', 'Millimètre de mercure'),
  ('bpm', 'Battements par minute'),
  ('°C', 'Degré Celsius'),
  ('g/L', 'Gramme par litre')
ON CONFLICT (id_unite) DO NOTHING;

-- Insertion des types de mesures
INSERT INTO type_mesure (libelle_type_mesure)
VALUES 
  ('Tension Diastolique'),
  ('Tension Systolique'),
  ('Pouls'),
  ('Température'),
  ('Protéines Urinaires')
ON CONFLICT (libelle_type_mesure) DO NOTHING;
