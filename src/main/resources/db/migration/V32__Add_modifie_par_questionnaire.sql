ALTER TABLE questionnaire
    ADD COLUMN IF NOT EXISTS modifie_par_id  VARCHAR(30),
    ADD COLUMN IF NOT EXISTS modifie_par_nom VARCHAR(100);
