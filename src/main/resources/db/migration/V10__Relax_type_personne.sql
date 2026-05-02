-- type_personne était NOT NULL (imposé par Hibernate au démarrage précédent)
-- On le rend nullable : toutes les entités ne sont pas des professionnels de santé
ALTER TABLE personne ALTER COLUMN type_personne DROP NOT NULL;
