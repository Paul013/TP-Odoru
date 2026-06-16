package org.example.tp_odoru.export;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Détails nécessaires pour créer un cours
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreationCoursImport {

    @Schema(description = "Utilisateur qui réalise l'action", example = "1")
    private int numActeur;

    @Schema(description = "Titre du cours", example = "Cours kata débutant")
    private String titre;

    @Schema(description = "Niveau cible", example = "2")
    private int nvCible;

    @Schema(description = "Lieu du cours", example = "Dojo central")
    private String lieu;

    @Schema(description = "Durée en minutes", example = "90")
    private int dureeMinutes;

    @Schema(description = "Date et heure du cours", example = "2026-04-30T18:30:00")
    private LocalDateTime date;

    @Schema(description = "Numéro de l'enseignant responsable", example = "1")
    private int numEnseignant;
}