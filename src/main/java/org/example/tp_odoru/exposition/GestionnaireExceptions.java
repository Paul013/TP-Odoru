package org.example.tp_odoru.exposition;

import jakarta.servlet.http.HttpServletRequest;
import org.example.tp_odoru.export.ErrorExport;
import org.example.tp_odoru.utilities.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

/**
 * Gestionnaire d'exceptions pour envoyer les bonnes erreurs HTTP
 */
@ControllerAdvice
public class GestionnaireExceptions {

    @ExceptionHandler(UtilisateurInexistantException.class)
    public ResponseEntity<ErrorExport> gereUtilisateurInexistant(HttpServletRequest request, UtilisateurInexistantException exception) {
        return new ResponseEntity<>(
                new ErrorExport(exception.getMessage(), exception.getClass().getSimpleName()),
                HttpStatus.NOT_FOUND
        );
    }

    @ExceptionHandler(CoursInexistantException.class)
    public ResponseEntity<ErrorExport> gereCoursInexistant(HttpServletRequest request, CoursInexistantException exception) {
        return new ResponseEntity<>(
                new ErrorExport(exception.getMessage(), exception.getClass().getSimpleName()),
                HttpStatus.NOT_FOUND
        );
    }

    @ExceptionHandler(CompetitionInexistanteException.class)
    public ResponseEntity<ErrorExport> gereCompetitionInexistante(HttpServletRequest request, CompetitionInexistanteException exception) {
        return new ResponseEntity<>(
                new ErrorExport(exception.getMessage(), exception.getClass().getSimpleName()),
                HttpStatus.NOT_FOUND
        );
    }

    @ExceptionHandler(BadgeInexistantException.class)
    public ResponseEntity<ErrorExport> gereBadgeInexistant(HttpServletRequest request, BadgeInexistantException exception) {
        return new ResponseEntity<>(
                new ErrorExport(exception.getMessage(), exception.getClass().getSimpleName()),
                HttpStatus.NOT_FOUND
        );
    }

    @ExceptionHandler({
            UtilisateurExistantException.class,
            EmailDejaUtiliseException.class,
            BadgeDejaExistantException.class,
            BadgeDejaAssocieException.class,
            PresenceDejaEnregistreeException.class,
            ResultatDejaExistantException.class
    })
    public ResponseEntity<ErrorExport> gereConflit(HttpServletRequest request, RuntimeException exception) {
        return new ResponseEntity<>(
                new ErrorExport(exception.getMessage(), exception.getClass().getSimpleName()),
                HttpStatus.CONFLICT
        );
    }

    @ExceptionHandler({
            NoteInvalideException.class,
            NiveauInvalideException.class,
            EleveNonInscritException.class,
            PorteurBadgeInexistantException.class,
            DateInvalideException.class
    })
    public ResponseEntity<ErrorExport> gereBadRequest(HttpServletRequest request, RuntimeException exception) {
        return new ResponseEntity<>(
                new ErrorExport(exception.getMessage(), exception.getClass().getSimpleName()),
                HttpStatus.BAD_REQUEST
        );
    }

    @ExceptionHandler(AccesInterditException.class)
    public ResponseEntity<ErrorExport> gereAccesInterdit(HttpServletRequest request, AccesInterditException exception) {
        return new ResponseEntity<>(
                new ErrorExport(exception.getMessage(), exception.getClass().getSimpleName()),
                HttpStatus.FORBIDDEN
        );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorExport> gereAutreException(HttpServletRequest request, Exception exception) {
        exception.printStackTrace();
        return new ResponseEntity<>(
                new ErrorExport(exception.getMessage(), exception.getClass().getSimpleName()),
                HttpStatus.INTERNAL_SERVER_ERROR
        );
    }
}