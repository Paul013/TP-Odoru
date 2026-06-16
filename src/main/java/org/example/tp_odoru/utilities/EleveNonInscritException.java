package org.example.tp_odoru.utilities;

/**
 * Exception levée lorsqu'un élève n'est pas inscrit à une session
 */
public class EleveNonInscritException extends RuntimeException {

    /**
     * Constructeur
     * @param s message d'erreur
     */
    public EleveNonInscritException(String s) {
        super(s);
    }
}