package org.example.tp_odoru.exposition;

import io.swagger.v3.oas.annotations.Operation;
import org.example.tp_odoru.entities.Presence;
import org.example.tp_odoru.export.BadgeageImport;
import org.example.tp_odoru.metier.PresenceService;
import org.springframework.web.bind.annotation.*;

/**
 * Contrôleur REST pour la simulation du boîtier de badgeage
 */
@RestController
@RequestMapping("/api/presences")
public class RestPresence {

    private final PresenceService presenceService;

    public RestPresence(PresenceService presenceService) {
        this.presenceService = presenceService;
    }

    @PostMapping("/badgeage")
    @Operation(summary = "Simule le badgeage d'un élève sur un cours")
    public Presence enregistrerBadgeage(@RequestBody BadgeageImport badgeageImport) {
        return presenceService.enregistrerBadgeage(
                badgeageImport.getCodeBadge(),
                badgeageImport.getCoursId()
        );
    }
}