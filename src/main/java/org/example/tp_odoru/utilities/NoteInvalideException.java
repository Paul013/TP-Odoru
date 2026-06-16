package org.example.tp_odoru.utilities;

/**
 * Exception levée lorsqu'une note est invalide
 */
public class NoteInvalideException extends RuntimeException {

    /**
     * Constructeur
     * @param s message d'erreur
     */
    public NoteInvalideException(String s) {
        super(s);
    }
}