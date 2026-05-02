-- Contexte Burkina Faso : zone géographique et date de naissance ne sont pas toujours connues

-- Rendre id_zone_residence optionnel dans patiente
ALTER TABLE patiente ALTER COLUMN id_zone_residence DROP NOT NULL;

-- Rendre date_naissance optionnel dans personne
ALTER TABLE personne ALTER COLUMN date_naissance DROP NOT NULL;

-- Rendre id_sexe optionnel dans personne (Hibernate mappe vers colonne "sexe", mais par sécurité)
ALTER TABLE personne ALTER COLUMN id_sexe DROP NOT NULL;
