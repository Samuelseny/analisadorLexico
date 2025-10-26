package com.Auxiliares;

public class Simbolos {

    /**
     * Verifica se o caractere é uma letra válida.
     *
     * @param caractere Código inteiro do caractere lido.
     * @return true se for letra e não for sublinhado '_'.
     */
    public static boolean isLetra(int caractere) {
        return Character.isLetter(caractere) && caractere != '_';
    }

    /**
     * Verifica se o caractere é uma letra ou dígito válido.
     *
     * @param caractere Código inteiro do caractere lido.
     * @return true se for letra ou dígito e não for sublinhado '_'.
     */
    public static boolean isLetraouDigito(int caractere) {
        return Character.isLetterOrDigit(caractere) && caractere != '_';
    }
}
