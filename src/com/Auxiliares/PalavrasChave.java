package com.Auxiliares;

public class PalavrasChave {

    // ============================
    // Definição das palavras reservadas
    // ============================

    private static final String IF = "if";
    private static final String ELSE = "else";
    private static final String WHILE = "while";
    private static final String FOR = "for";
    private static final String INT = "int";
    private static final String FLOAT = "float";
    private static final String CHAR = "char";
    private static final String STRING = "string";
    private static final String BOOLEAN = "boolean";
    private static final String TRUE = "true";   // NOVO
    private static final String FALSE = "false"; // NOVO
    private static final String VOID = "void";
    private static final String RETURN = "return";
    private static final String MAIN = "main";

    // ============================
    // Verifica se é palavra-chave
    // ============================

    public static boolean isPalavraChave(StringBuffer palavra) {
        String p = palavra.toString();

        return p.equals(IF) || p.equals(ELSE) || p.equals(WHILE) || p.equals(FOR)
                || p.equals(INT) || p.equals(FLOAT) || p.equals(CHAR)
                || p.equals(STRING) || p.equals(BOOLEAN)
                || p.equals(TRUE) || p.equals(FALSE) // NOVO
                || p.equals(VOID) || p.equals(RETURN)
                || p.equals(MAIN);
    }

    // ============================
    // Retorna o tipo do token da palavra-chave
    // ============================

    public static int tipoPalavraChave(StringBuffer palavra) {
        String p = palavra.toString();

        if (p.equals(IF)) return Token.IF;
        if (p.equals(ELSE)) return Token.ELSE;
        if (p.equals(WHILE)) return Token.WHILE;
        if (p.equals(FOR)) return Token.FOR;
        if (p.equals(INT)) return Token.INT;
        if (p.equals(FLOAT)) return Token.FLOAT;
        if (p.equals(CHAR)) return Token.CHAR;
        if (p.equals(STRING)) return Token.STRING;
        if (p.equals(BOOLEAN)) return Token.BOOLEAN;
        if (p.equals(TRUE)) return Token.TRUE;   // NOVO
        if (p.equals(FALSE)) return Token.FALSE; // NOVO
        if (p.equals(VOID)) return Token.VOID;
        if (p.equals(RETURN)) return Token.RETURN;
        if (p.equals(MAIN)) return Token.MAIN;

        return -1; // não é palavra reservada
    }
}
