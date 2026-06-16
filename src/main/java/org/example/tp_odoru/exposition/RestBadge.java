package org.example.tp_odoru.exposition;

import io.swagger.v3.oas.annotations.Operation;
import org.example.tp_odoru.entities.Badge;
import org.example.tp_odoru.export.AssociationBadgeImport;
import org.example.tp_odoru.export.DissociationBadgeImport;
import org.example.tp_odoru.metier.BadgeService;
import org.springframework.web.bind.annotation.*;

/**
 * Contrôleur REST pour la ressource badges
 */
@RestController
@RequestMapping("/api/badges")
public class RestBadge {

    private final BadgeService badgeService;

    public RestBadge(BadgeService badgeService) {
        this.badgeService = badgeService;
    }

    @GetMapping("{code}")
    @Operation(summary = "Récupère un badge par son code")
    public Badge getBadge(@PathVariable("code") String codeBadge) {
        return badgeService.getBadgeParCode(codeBadge);
    }

    @PostMapping("/association")
    @Operation(summary = "Associe un badge à un élève")
    public Badge associerBadge(@RequestBody AssociationBadgeImport badgeImport) {
        return badgeService.associerBadge(
                badgeImport.getNumActeur(),
                badgeImport.getCodeBadge(),
                badgeImport.getNumEleve()
        );
    }

    @PostMapping("/dissociation")
    @Operation(summary = "Dissocie un badge")
    public Badge dissocierBadge(@RequestBody DissociationBadgeImport badgeImport) {
        return badgeService.dissocierBadge(
                badgeImport.getNumActeur(),
                badgeImport.getCodeBadge()
        );
    }
}