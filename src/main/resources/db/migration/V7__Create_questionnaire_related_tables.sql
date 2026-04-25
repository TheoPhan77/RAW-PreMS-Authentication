-- Table pour les antécédents médicaux
CREATE TABLE questionnaire_antecedent_medical (
  id UUID DEFAULT gen_random_uuid() PRIMARY KEY,
  id_questionnaire UUID NOT NULL,
  antecedent VARCHAR(100) NOT NULL,
  FOREIGN KEY (id_questionnaire) REFERENCES questionnaire(id_questionnaire) ON DELETE CASCADE
);

-- Table pour les antécédents obstétriques
CREATE TABLE questionnaire_antecedent_obstetrique (
  id UUID DEFAULT gen_random_uuid() PRIMARY KEY,
  id_questionnaire UUID NOT NULL,
  antecedent VARCHAR(100) NOT NULL,
  FOREIGN KEY (id_questionnaire) REFERENCES questionnaire(id_questionnaire) ON DELETE CASCADE
);

-- Table pour les traitements médicaux
CREATE TABLE questionnaire_traitement (
  id UUID DEFAULT gen_random_uuid() PRIMARY KEY,
  id_questionnaire UUID NOT NULL,
  traitement TEXT NOT NULL,
  FOREIGN KEY (id_questionnaire) REFERENCES questionnaire(id_questionnaire) ON DELETE CASCADE
);

-- Index pour les recherches
CREATE INDEX idx_antecedent_medical_questionnaire ON questionnaire_antecedent_medical(id_questionnaire);
CREATE INDEX idx_antecedent_obstetrique_questionnaire ON questionnaire_antecedent_obstetrique(id_questionnaire);
CREATE INDEX idx_traitement_questionnaire ON questionnaire_traitement(id_questionnaire);
