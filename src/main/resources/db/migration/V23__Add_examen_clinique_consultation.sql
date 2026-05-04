-- V23 : Ajout des colonnes d'examen clinique dans consultation
-- Ces champs étaient dans le questionnaire (1 par grossesse) — ils passent dans consultation (1 par visite)

ALTER TABLE consultation
    ADD COLUMN IF NOT EXISTS saignements             VARCHAR(30),
    ADD COLUMN IF NOT EXISTS fievre                  BOOLEAN,
    ADD COLUMN IF NOT EXISTS febricite_mesure         NUMERIC(4,1),
    ADD COLUMN IF NOT EXISTS ecoulement_liquide       VARCHAR(20),
    ADD COLUMN IF NOT EXISTS depigmentation_peau      BOOLEAN,
    ADD COLUMN IF NOT EXISTS hta_systolique           INTEGER,
    ADD COLUMN IF NOT EXISTS hta_diastolique          INTEGER,
    ADD COLUMN IF NOT EXISTS perimetre_brachial       NUMERIC(5,1),
    ADD COLUMN IF NOT EXISTS hauteur_uterine          NUMERIC(5,1),
    ADD COLUMN IF NOT EXISTS position_foetus          VARCHAR(30),
    ADD COLUMN IF NOT EXISTS drepanocytose            BOOLEAN,
    ADD COLUMN IF NOT EXISTS diabete_preexistant      BOOLEAN,
    ADD COLUMN IF NOT EXISTS diabete_preexistant_glycemie VARCHAR(50),
    ADD COLUMN IF NOT EXISTS diabete_gestationnel     BOOLEAN,
    ADD COLUMN IF NOT EXISTS diabete_gestationnel_desc VARCHAR(200);
