package org.example.tp_odoru.utilities;

/**
 * Exception levée lorsqu'une compétition est introuvable
 */
public class CompetitionInexistanteException extends RuntimeException {

    /**
     * Constructeur
     * @param s message d'erreur
     */
    public CompetitionInexistanteException(String s) {
        super(s);
    }
}