package org.example.tp_odoru.export;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Détails nécessaires pour saisir un résultat de compétition
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SaisieResultatImport {

    @Schema(description = "Utilisateur qui réalise l'action", example = "ens01")
    private Integer numActeur;

    @Schema(description = "Identifiant de la compétition", example = "1")
    private Long competitionId;

    @Schema(description = "Numéro de l'élève", example = "eleve01")
    private Integer numEleve;

    @Schema(description = "Note obtenue", example = "7.5")
    private double note;
}