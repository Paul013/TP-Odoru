package org.example.tp_odoru.exposition;

import io.swagger.v3.oas.annotations.Operation;
import org.example.tp_odoru.metier.StatistiqueService;
import org.springframework.web.bind.annotation.*;

/**
 * Contrôleur REST pour les statistiques
 */
@RestController
@RequestMapping("/api/statistiques")
public class RestStatistique {

    private final StatistiqueService statistiqueService;

    public RestStatistique(StatistiqueService statistiqueService) {
        this.statistiqueService = statistiqueService;
    }

    @GetMapping("/cours/nombre")
    @Operation(summary = "Récupère le nombre total de cours")
    public long getNombreCours() {
        return statistiqueService.getNombreCours();
    }

    @GetMapping("/cours/moyenne-presences")
    @Operation(summary = "Récupère la moyenne d'élèves présents par cours")
    public double getMoyenneElevesPresentsParCours() {
        return statistiqueService.getMoyenneElevesPresentsParCours();
    }
}