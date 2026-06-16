package org.example.tp_odoru.export;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Détails nécessaires pour créer une compétition
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreationCompetitionImport {

    @Schema(description = "Utilisateur qui réalise l'action", example = "1")
    private Integer numActeur;

    @Schema(description = "Titre de la compétition", example = "Compétition régionale")
    private String titre;

    @Schema(description = "Niveau cible", example = "3")
    private int nvCible;

    @Schema(description = "Lieu", example = "Gymnase Toulouse")
    private String lieu;

    @Schema(description = "Durée en minutes", example = "180")
    private int dureeMinutes;

    @Schema(description = "Date et heure de la compétition", example = "2026-05-10T09:00:00")
    private LocalDateTime date;

    @Schema(description = "Numéro de l'enseignant responsable", example = "ens01")
    private Integer numEnseignant;
}