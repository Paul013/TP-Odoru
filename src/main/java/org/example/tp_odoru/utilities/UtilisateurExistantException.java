package org.example.tp_odoru.utilities;

/**
 * Exception levée lorsqu'un utilisateur existe déjà
 */
public class UtilisateurExistantException extends RuntimeException {

    /**
     * Constructeur
     * @param s message d'erreur
     */
    public UtilisateurExistantException(String s) {
        super(s);
    }
}