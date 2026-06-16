package org.example.tp_odoru.exposition;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import org.example.tp_odoru.entities.Role;
import org.example.tp_odoru.entities.Utilisateur;
import org.example.tp_odoru.metier.UtilisateurService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Contrôleur REST pour la ressource utilisateurs
 */
@RestController
@RequestMapping("/api/utilisateurs")
public class RestUtilisateur {

    private final UtilisateurService utilisateurService;

    public RestUtilisateur(UtilisateurService utilisateurService) {
        this.utilisateurService = utilisateurService;
    }

    @GetMapping("{id}")
    @Operation(summary = "Récupère un utilisateur")
    public Utilisateur getUtilisateur(
            @Parameter(description = "Numéro utilisateur", example = "eleve01")
            @PathVariable("id") int numUtilisateur) {
        return utilisateurService.getUtilisateur(numUtilisateur);
    }

    @GetMapping
    @Operation(summary = "Récupère tous les utilisateurs")
    public Iterable<Utilisateur> getTousLesUtilisateurs() {
        return utilisateurService.getTousLesUtilisateurs();
    }

    @PostMapping
    @Operation(summary = "Crée un utilisateur")
    public Utilisateur creerUtilisateur(@RequestBody Utilisateur utilisateur) {
        return utilisateurService.creerUtilisateur(utilisateur);
    }

    @GetMapping("/role/{role}")
    @Operation(summary = "Récupère les utilisateurs d'un rôle donné")
    public List<Utilisateur> getUtilisateursParRole(@PathVariable("role") Role role) {
        return utilisateurService.getUtilisateursParRole(role);
    }

    @GetMapping("/inscrits/{niveau}")
    @Operation(summary = "Récupère les élèves inscrits automatiquement à un niveau")
    public List<Utilisateur> getElevesInscritsAuNiveau(@PathVariable("niveau") int niveau) {
        return utilisateurService.getElevesInscritsAuNiveau(niveau);
    }
}