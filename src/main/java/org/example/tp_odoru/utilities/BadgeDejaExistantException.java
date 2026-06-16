package org.example.tp_odoru.utilities;

/**
 * Exception levée lorsqu'un badge existe déjà
 */
public class BadgeDejaExistantException extends RuntimeException {

    /**
     * Constructeur
     * @param s message d'erreur
     */
    public BadgeDejaExistantException(String s) {
        super(s);
    }
}