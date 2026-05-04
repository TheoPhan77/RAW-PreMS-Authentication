package com.projetsante.authentication.controllers;

import com.projet.sante.dto.QuestionnaireDTO;
import com.projet.sante.entity.Questionnaire;
import com.projet.sante.service.QuestionnaireService;
import com.projetsante.authentication.utils.JwtGenerator;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/questionnaires")
@RequiredArgsConstructor
public class QuestionnaireController {

    private final QuestionnaireService questionnaireService;

    // GET /questionnaires/patiente/{patienteId} — tous les questionnaires d'une patiente
    @GetMapping("/patiente/{patienteId}")
    public ResponseEntity<List<Questionnaire>> getByPatiente(@PathVariable String patienteId) {
        return ResponseEntity.ok(questionnaireService.getQuestionnairesByPatiente(patienteId));
    }

    // GET /questionnaires/grossesse/{grossesseId} — questionnaire actif d'une grossesse
    @GetMapping("/grossesse/{grossesseId}")
    public ResponseEntity<Questionnaire> getByGrossesse(@PathVariable Long grossesseId) {
        Questionnaire q = questionnaireService.getQuestionnaireByGrossesse(grossesseId);
        if (q == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(q);
    }

    // POST /questionnaires/grossesse/{grossesseId}/patiente/{patienteId} — créer ou mettre à jour
    @PostMapping("/grossesse/{grossesseId}/patiente/{patienteId}")
    public ResponseEntity<Questionnaire> sauvegarder(
            @PathVariable Long grossesseId,
            @PathVariable String patienteId,
            @RequestBody QuestionnaireDTO dto) {
        return ResponseEntity.ok(questionnaireService.sauvegarderQuestionnaire(patienteId, grossesseId, dto));
    }

    // GET /questionnaires/dossier/{patienteId} — dossier de santé de la patiente (sans grossesse)
    @GetMapping("/dossier/{patienteId}")
    public ResponseEntity<Questionnaire> getDossier(@PathVariable String patienteId) {
        Questionnaire q = questionnaireService.getDossierPatiente(patienteId);
        if (q == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(q);
    }

    // POST /questionnaires/dossier/{patienteId} — créer/màj le dossier de santé (sans grossesse)
    @PostMapping("/dossier/{patienteId}")
    public ResponseEntity<Questionnaire> sauvegarderDossier(
            @PathVariable String patienteId,
            @RequestBody QuestionnaireDTO dto) {
        return ResponseEntity.ok(questionnaireService.sauvegarderDossierPatiente(patienteId, dto));
    }

    // PUT /questionnaires/{id} — mettre à jour un questionnaire existant
    @PutMapping("/{id}")
    public ResponseEntity<Questionnaire> mettreAJour(
            @PathVariable UUID id,
            @RequestBody QuestionnaireDTO dto) {
        return ResponseEntity.ok(questionnaireService.mettreAJour(id, dto));
    }

    // PUT /questionnaires/{id}/valider — réservé au médecin PRINCIPAL
    @PutMapping("/{id}/valider")
    public ResponseEntity<Void> valider(@PathVariable UUID id, HttpServletRequest request) {
        String token = extraireToken(request);
        String role = token != null ? JwtGenerator.getRoleFromJwt(token) : null;
        if (!isPrincipalRole(role)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
        questionnaireService.validerQuestionnaire(id);
        return ResponseEntity.ok().build();
    }

    private String extraireToken(HttpServletRequest request) {
        String bearer = request.getHeader("Authorization");
        return (bearer != null && bearer.startsWith("Bearer ")) ? bearer.substring(7) : null;
    }

    private boolean isPrincipalRole(String role) {
        return "PRINCIPAL".equals(role) || "MEDECIN_PRINCIPAL".equals(role);
    }
}
