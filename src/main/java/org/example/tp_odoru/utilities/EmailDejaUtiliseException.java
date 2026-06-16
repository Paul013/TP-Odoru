package org.example.tp_odoru.utilities;

/**
 * Exception levée lorsqu'un email est déjà utilisé
 */
public class EmailDejaUtiliseException extends RuntimeException {

    /**
     * Constructeur
     * @param s message d'erreur
     */
    public EmailDejaUtiliseException(String s) {
        super(s);
    }
}