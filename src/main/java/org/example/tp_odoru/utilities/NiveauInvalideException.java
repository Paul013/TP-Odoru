package org.example.tp_odoru.utilities;

/**
 * Exception levée lorsqu'un niveau est invalide ou insuffisant
 */
public class NiveauInvalideException extends RuntimeException {

    /**
     * Constructeur
     * @param s message d'erreur
     */
    public NiveauInvalideException(String s) {
        super(s);
    }
}