package org.example.tp_odoru.utilities;

/**
 * Exception levée lorsqu'un badge est introuvable
 */
public class BadgeInexistantException extends RuntimeException {

    /**
     * Constructeur
     * @param s message d'erreur
     */
    public BadgeInexistantException(String s) {
        super(s);
    }
}