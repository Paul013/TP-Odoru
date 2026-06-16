package org.example.tp_odoru.utilities;

/**
 * Exception levée lorsqu'un utilisateur est introuvable
 */
public class UtilisateurInexistantException extends RuntimeException {

    /**
     * Constructeur
     * @param s message d'erreur
     */
    public UtilisateurInexistantException(String s) {
        super(s);
    }
}