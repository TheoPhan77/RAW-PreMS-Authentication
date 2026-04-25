-- =============================================================
-- V5__Reset_default_account_passwords.sql — Réinitialiser les mots de passe
-- =============================================================
-- Cette migration remet à zéro les mots de passe des comptes de test
-- Password "test123" hash bcrypt (10 rounds):
-- $2a$10$dXJ3SW6G7P50eS2QILU9a.yQvnH/A6/tUj13wWseC34wWLEoJ.legwef (test123)

-- Pour faciliter les tests, on utilise un mot de passe simple
-- Hash bcrypt pour "password" : $2a$10$slYQmyNdGzin7olVVCb1Be7DlH.PKZbv5H8KnzzVgXXbVxzy71l2m
UPDATE compte_utilisateur 
SET mot_de_passe_hash = '$2a$10$slYQmyNdGzin7olVVCb1Be7DlH.PKZbv5H8KnzzVgXXbVxzy71l2m'
WHERE identifiant IN ('eric', 'marie', 'jean');
