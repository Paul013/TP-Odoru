package org.example.tp_odoru.exposition;

import io.swagger.v3.oas.annotations.Operation;
import org.example.tp_odoru.entities.Cours;
import org.example.tp_odoru.entities.Presence;
import org.example.tp_odoru.entities.Utilisateur;
import org.example.tp_odoru.export.CreationCoursImport;
import org.example.tp_odoru.metier.CoursService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Contrôleur REST pour la ressource cours
 */
@RestController
@RequestMapping("/api/cours")
public class RestCours {

    private final CoursService coursService;

    public RestCours(CoursService coursService) {
        this.coursService = coursService;
    }

    @GetMapping("{id}")
    @Operation(summary = "Récupère un cours")
    public Cours getCours(@PathVariable("id") Long coursId) {
        return coursService.getCours(coursId);
    }

    @GetMapping
    @Operation(summary = "Récupère tous les cours")
    public Iterable<Cours> getTousLesCours() {
        return coursService.getTousLesCours();
    }

    @PostMapping
    @Operation(summary = "Crée un cours")
    public Cours creerCours(@RequestBody CreationCoursImport coursImport) {
        return coursService.creerCours(
                coursImport.getNumActeur(),
                coursImport.getTitre(),
                coursImport.getNvCible(),
                coursImport.getLieu(),
                coursImport.getDureeMinutes(),
                coursImport.getDate(),
                coursImport.getNumEnseignant()
        );
    }

    @GetMapping("/niveau/{niveau}")
    @Operation(summary = "Récupère les cours d'un niveau")
    public List<Cours> getCoursParNiveau(@PathVariable("niveau") int niveau) {
        return coursService.getCoursParNiveau(niveau);
    }

    @GetMapping("/enseignant/{id}")
    @Operation(summary = "Récupère les cours enseignés par un enseignant")
    public List<Cours> getCoursEnseignesPar(@PathVariable("id") Integer numUtilisateur) {
        return coursService.getCoursEnseignesPar(numUtilisateur);
    }

    @GetMapping("{id}/inscrits")
    @Operation(summary = "Récupère les élèves inscrits automatiquement à un cours")
    public List<Utilisateur> getElevesInscrits(@PathVariable("id") Long coursId) {
        return coursService.getElevesInscrits(coursId);
    }

    @GetMapping("{id}/presences")
    @Operation(summary = "Récupère les présences réelles à un cours")
    public List<Presence> getPresencesDuCours(@PathVariable("id") Long coursId) {
        return coursService.getPresencesDuCours(coursId);
    }

    @GetMapping("/suivis/{id}")
    @Operation(summary = "Récupère les cours réellement suivis par un élève")
    public List<Presence> getCoursSuivisParEleve(@PathVariable("id") Integer numUtilisateur) {
        return coursService.getCoursSuivisParEleve(numUtilisateur);
    }
}