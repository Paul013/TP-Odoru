package org.example.tp_odoru.utilities;

/**
 * Exception levée lorsqu'aucun porteur n'est associé à un badge
 */
public class PorteurBadgeInexistantException extends RuntimeException {

    /**
     * Constructeur
     * @param s message d'erreur
     */
    public PorteurBadgeInexistantException(String s) {
        super(s);
    }
}