package org.example.tp_odoru.utilities;

/**
 * Exception levée lorsqu'une présence a déjà été enregistrée
 */
public class PresenceDejaEnregistreeException extends RuntimeException {

    /**
     * Constructeur
     * @param s message d'erreur
     */
    public PresenceDejaEnregistreeException(String s) {
        super(s);
    }
}