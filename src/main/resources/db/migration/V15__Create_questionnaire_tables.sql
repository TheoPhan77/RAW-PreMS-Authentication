-- =====================================================================
-- Tables du questionnaire de suivi prénatal (basé sur carnet burkinabé)
-- =====================================================================

CREATE TABLE IF NOT EXISTS questionnaire (
    id_questionnaire      UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    id_patiente           VARCHAR(8) NOT NULL,
    id_grossesse          BIGINT,
    date_creation         TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    date_modification     TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    statut                VARCHAR(20) DEFAULT 'BROUILLON',

    -- Informations démographiques
    date_accouchement_prevue    DATE,
    date_accouchement_effective DATE,
    lieu_residence              VARCHAR(200),
    personne_transport          VARCHAR(200),
    lieu_prevu_accouchement     VARCHAR(100),
    date_dernieres_regles       DATE,
    semaines_amenorrhees        INT,

    -- Âge et facteurs de risque
    age                   INT,
    age_risque            BOOLEAN,

    -- Grossesse
    grossesse_multiple    BOOLEAN,
    nombre_grossesses     INT,
    couple_stable         BOOLEAN,
    grossesse_desiree     BOOLEAN,

    -- Mode de vie
    milieu_vie            VARCHAR(50),
    allaitement           VARCHAR(20),
    alcool                BOOLEAN,

    -- Groupe sanguin
    groupe_sanguin_mere   VARCHAR(5),
    rhesus_mere           VARCHAR(10),
    groupe_sanguin_pere   VARCHAR(5),
    rhesus_pere           VARCHAR(10),

    -- Fraterie
    nb_enfants_total      INT,
    nb_enfants_decedes    INT,
    causes_deces_enfants  TEXT,

    -- Symptômes et signes cliniques
    imc                   DOUBLE PRECISION,
    poids                 DOUBLE PRECISION,
    taille                DOUBLE PRECISION,
    saignements           VARCHAR(100),
    fievre                BOOLEAN,
    febricide_mesure      DOUBLE PRECISION,
    ecoulement_liquide    VARCHAR(100),
    depigmentation_peau   BOOLEAN,
    mutilations           BOOLEAN,
    maltraitance          BOOLEAN,
    drogues               BOOLEAN,

    -- Examen clinique
    touche_vaginal_perimetre        INT,
    touche_vaginal_hauteur_uterine  INT,
    position_foetus                 VARCHAR(100),

    -- Observance médicamenteuse
    observance_fer        BOOLEAN,
    observance_acide_folique BOOLEAN,

    -- Pathologies CPDPN
    hypertension_systolique   INT,
    hypertension_diastolique  INT,
    dreapanocytose            BOOLEAN,
    antecedent_psychiatrique  BOOLEAN,

    -- Diabète
    diabete_preexistant              BOOLEAN,
    diabete_preexistant_jeun         VARCHAR(50),
    diabete_preexistant_post2h       VARCHAR(50),
    diabete_gestationnel             BOOLEAN,
    diabete_gestationnel_description TEXT,

    -- Examens biologiques
    bandelette                  BOOLEAN,
    bandelette_observation      TEXT,
    echographie                 BOOLEAN,
    echographie_description     TEXT,
    dosage_bhcg                 BOOLEAN,
    dosage_bhcg_observation     TEXT,
    dose_agglutinines           BOOLEAN,
    dose_agglutinines_observation TEXT,
    vih                         BOOLEAN,
    hepatite                    BOOLEAN,
    glycemie                    BOOLEAN,

    -- Vaccinations
    vaccin_antitetanique        VARCHAR(20),
    vaccin_antipalludique       VARCHAR(20),
    vaccin_coqueluche           VARCHAR(20),

    -- Conclusion médecin
    notes_medecin               TEXT,
    suivi_intensif_conseille    BOOLEAN
);

CREATE TABLE IF NOT EXISTS questionnaire_antecedent_medical (
    id            UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    id_questionnaire UUID NOT NULL REFERENCES questionnaire(id_questionnaire) ON DELETE CASCADE,
    antecedent    VARCHAR(200) NOT NULL
);

CREATE TABLE IF NOT EXISTS questionnaire_antecedent_obstetrique (
    id            UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    id_questionnaire UUID NOT NULL REFERENCES questionnaire(id_questionnaire) ON DELETE CASCADE,
    antecedent    VARCHAR(200) NOT NULL
);

CREATE TABLE IF NOT EXISTS questionnaire_traitement (
    id            UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    id_questionnaire UUID NOT NULL REFERENCES questionnaire(id_questionnaire) ON DELETE CASCADE,
    traitement    VARCHAR(500) NOT NULL
);

CREATE INDEX IF NOT EXISTS idx_questionnaire_patiente ON questionnaire(id_patiente);
CREATE INDEX IF NOT EXISTS idx_questionnaire_grossesse ON questionnaire(id_grossesse);
