package org.example.tp_odoru.export;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Simulation du boîtier de badgeage
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BadgeageImport {

    @Schema(description = "Code du badge présenté au boîtier", example = "BADGE-12345")
    private String codeBadge;

    @Schema(description = "Identifiant du cours", example = "1")
    private Long coursId;
}