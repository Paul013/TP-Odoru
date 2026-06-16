package org.example.tp_odoru.utilities;

/**
 * Exception levée lorsqu'un utilisateur n'a pas les droits nécessaires
 */
public class AccesInterditException extends RuntimeException {

    /**
     * Constructeur
     * @param s message d'erreur
     */
    public AccesInterditException(String s) {
        super(s);
    }
}