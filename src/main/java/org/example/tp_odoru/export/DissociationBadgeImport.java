package org.example.tp_odoru.export;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Détails nécessaires pour dissocier un badge
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DissociationBadgeImport {

    @Schema(description = "Utilisateur qui réalise l'action", example = "sec01")
    private Integer numActeur;

    @Schema(description = "Code du badge", example = "BADGE-12345")
    private String codeBadge;
}