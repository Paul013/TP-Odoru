package org.example.tp_odoru.export;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Détails nécessaires pour associer un badge
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AssociationBadgeImport {

    @Schema(description = "Utilisateur qui réalise l'action", example = "sec01")
    private Integer numActeur;

    @Schema(description = "Code du badge", example = "BADGE-12345")
    private String codeBadge;

    @Schema(description = "Numéro de l'élève", example = "eleve01")
    private Integer numEleve;
}