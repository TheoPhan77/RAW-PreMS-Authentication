INSERT INTO sexe (id_sexe, libelle_sexe)
VALUES
  ('M', 'Masculin'),
  ('F', 'Feminin')
ON CONFLICT (id_sexe) DO NOTHING;
