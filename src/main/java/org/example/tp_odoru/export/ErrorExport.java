package org.example.tp_odoru.export;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * Classe représentant les erreurs en JSON
 */
@Data
@AllArgsConstructor
public class ErrorExport {

    /**
     * Message d'erreur
     */
    @Schema(description = "Message d'erreur", example = "Utilisateur introuvable")
    private final String message;

    /**
     * Type de l'exception
     */
    @Schema(description = "Type de l'exception", example = "UtilisateurInexistantException")
    private final String exceptionType;
}