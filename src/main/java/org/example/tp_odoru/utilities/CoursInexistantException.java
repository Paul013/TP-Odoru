package org.example.tp_odoru.utilities;

/**
 * Exception levée lorsqu'un cours est introuvable
 */
public class CoursInexistantException extends RuntimeException {

    /**
     * Constructeur
     * @param s message d'erreur
     */
    public CoursInexistantException(String s) {
        super(s);
    }
}