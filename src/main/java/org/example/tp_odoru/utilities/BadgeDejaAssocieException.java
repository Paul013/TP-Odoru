package org.example.tp_odoru.utilities;

/**
 * Exception levée lorsqu'un élève possède déjà un badge
 */
public class BadgeDejaAssocieException extends RuntimeException {

    /**
     * Constructeur
     * @param s message d'erreur
     */
    public BadgeDejaAssocieException(String s) {
        super(s);
    }
}