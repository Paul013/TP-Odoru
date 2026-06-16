package org.example.tp_odoru.utilities;

/**
 * Exception levée lorsqu'un résultat existe déjà pour un élève et une compétition
 */
public class ResultatDejaExistantException extends RuntimeException {

    /**
     * Constructeur
     * @param s message d'erreur
     */
    public ResultatDejaExistantException(String s) {
        super(s);
    }
}