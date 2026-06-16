package org.example.tp_odoru.exposition;

import io.swagger.v3.oas.annotations.Operation;
import org.example.tp_odoru.entities.Competition;
import org.example.tp_odoru.entities.ResultatCompetition;
import org.example.tp_odoru.export.CreationCompetitionImport;
import org.example.tp_odoru.export.SaisieResultatImport;
import org.example.tp_odoru.metier.CompetitionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Contrôleur REST pour la ressource compétitions
 */
@RestController
@RequestMapping("/api/competitions")
public class RestCompetition {

    private final CompetitionService competitionService;

    public RestCompetition(CompetitionService competitionService) {
        this.competitionService = competitionService;
    }

    @GetMapping("{id}")
    @Operation(summary = "Récupère une compétition")
    public Competition getCompetition(@PathVariable("id") Long competitionId) {
        return competitionService.getCompetition(competitionId);
    }

    @GetMapping
    @Operation(summary = "Récupère toutes les compétitions")
    public Iterable<Competition> getToutesLesCompetitions() {
        return competitionService.getToutesLesCompetitions();
    }

    @PostMapping
    @Operation(summary = "Crée une compétition")
    public Competition creerCompetition(@RequestBody CreationCompetitionImport competitionImport) {
        return competitionService.creerCompetition(
                competitionImport.getNumActeur(),
                competitionImport.getTitre(),
                competitionImport.getNvCible(),
                competitionImport.getLieu(),
                competitionImport.getDureeMinutes(),
                competitionImport.getDate(),
                competitionImport.getNumEnseignant()
        );
    }

    @PostMapping("/resultats")
    @Operation(summary = "Saisit un résultat de compétition")
    public ResultatCompetition saisirResultat(@RequestBody SaisieResultatImport resultatImport) {
        return competitionService.saisirResultat(
                resultatImport.getNumActeur(),
                resultatImport.getCompetitionId(),
                resultatImport.getNumEleve(),
                resultatImport.getNote()
        );
    }

    @GetMapping("/niveau/{niveau}")
    @Operation(summary = "Récupère les compétitions d'un niveau")
    public List<Competition> getCompetitionsParNiveau(@PathVariable("niveau") int niveau) {
        return competitionService.getCompetitionsParNiveau(niveau);
    }

    @GetMapping("/enseignant/{id}")
    @Operation(summary = "Récupère les compétitions encadrées par un enseignant")
    public List<Competition> getCompetitionsEncadreesPar(@PathVariable("id") int numUtilisateur) {
        return competitionService.getCompetitionsEncadreesPar(numUtilisateur);
    }
}