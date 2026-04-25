CREATE TABLE questionnaire (
  id_questionnaire UUID DEFAULT gen_random_uuid() PRIMARY KEY,
  id_patiente UUID NOT NULL,
  date_creation TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  date_modification TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  statut VARCHAR(20) DEFAULT 'BROUILLON' CHECK (statut IN ('BROUILLON', 'COMPLET', 'VALIDE')),
  
  -- Informations démographiques
  date_accouchement_prevue DATE,
  date_accouchement_effective DATE,
  lieu_residence VARCHAR(255),
  personne_transport VARCHAR(255),
  
  -- Âge et facteurs
  age INT,
  age_risque BOOLEAN DEFAULT FALSE,
  
  -- Grossesse
  grossesse_multiple BOOLEAN DEFAULT FALSE,
  nombre_grossesses INT,
  couple_stable BOOLEAN,
  grossesse_desire BOOLEAN,
  
  -- Mode de vie
  milieu_vie VARCHAR(50), -- PRECAIRE, ZONES_OCCUPEES, NORMAL
  allaitement BOOLEAN,
  alcool BOOLEAN,
  
  -- Symptômes et signes
  imc DECIMAL(5, 2),
  saignements VARCHAR(50), -- ABSENT, DEBUT, ACTUEL
  fievre BOOLEAN DEFAULT FALSE,
  febricide_mesure DECIMAL(4, 1),
  ecoulement_liquide VARCHAR(50), -- RUPTURE_POCHE, AUTRE, NON
  depigmentation_peau BOOLEAN DEFAULT FALSE,
  
  -- Examen clinique
  touche_vaginal_perimetre INT,
  touche_vaginal_hauteur_uterine INT,
  
  -- Observations
  observance_medicaments BOOLEAN,
  
  -- Pathologies (CPPDN)
  hypertension_systolique INT,
  hypertension_diastolique INT,
  dreapanocytose BOOLEAN DEFAULT FALSE,
  
  -- Diabète
  diabete_preexistant BOOLEAN DEFAULT FALSE,
  diabete_preexistant_jeun VARCHAR(100),
  diabete_preexistant_post2h VARCHAR(100),
  
  diabete_gestationnel BOOLEAN DEFAULT FALSE,
  diabete_gestationnel_description TEXT,
  
  -- Examens biologiques
  bandelette BOOLEAN DEFAULT FALSE,
  bandelette_observation TEXT,
  
  echographie BOOLEAN DEFAULT FALSE,
  echographie_description TEXT,
  
  dosage_bhcg BOOLEAN DEFAULT FALSE,
  dosage_bhcg_observation TEXT,
  
  dose_agglutinines BOOLEAN DEFAULT FALSE,
  dose_agglutinines_observation TEXT,
  
  vih BOOLEAN DEFAULT FALSE,
  hepatite BOOLEAN DEFAULT FALSE,
  glycemie BOOLEAN DEFAULT FALSE,
  
  -- Groupes sanguins
  groupe_sanguin_mere VARCHAR(10),
  rhesus_mere VARCHAR(5),
  groupe_sanguin_pere VARCHAR(10),
  rhesus_pere VARCHAR(5),
  
  -- Position fœtus
  position_foetus VARCHAR(50), -- NORMAL, TROMPE, AMPOULE_UTERINE
  
  -- Vaccinations
  vaccinations VARCHAR(50), -- A_JOUR, NON_A_JOUR, INCONNU
  
  antecedent_psychiatrique BOOLEAN DEFAULT FALSE,
  
  CONSTRAINT fk_questionnaire_patiente FOREIGN KEY (id_patiente) REFERENCES patiente(id_patiente)
);

-- Index pour les requêtes courantes
CREATE INDEX idx_questionnaire_patiente ON questionnaire(id_patiente);
CREATE INDEX idx_questionnaire_statut ON questionnaire(statut);
CREATE INDEX idx_questionnaire_date_creation ON questionnaire(date_creation DESC);
