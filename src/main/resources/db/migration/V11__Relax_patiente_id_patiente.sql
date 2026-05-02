-- id_patiente est un vestige d'une ancienne version de l'entité Patiente
-- L'entité actuelle utilise id_personne comme PK (via @MapsId), id_patiente n'est plus géré
ALTER TABLE patiente ALTER COLUMN id_patiente DROP NOT NULL;
