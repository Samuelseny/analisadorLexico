package com.Auxiliares;

public class PalavrasChave {

    private static final String CHAR = "char";
    private static final String ELSE = "else";
    private static final String FALSE = "false";
    private static final String TRUE = "true";
    private static final String INT = "int";
    private static final String FLOAT = "float";
    private static final String BOOLEAN = "boolean";
    private static final String IF = "if";
    private static final String MAIN = "main";
    private static final String OUT = "out";
    private static final String PRINTF = "printf";
    private static final String RETURN = "return";
    private static final String STATIC = "static";
    private static final String VOID = "void";
    private static final String WHILE = "while";

    public static boolean isPalavraChave(StringBuffer palavra) {
        String p = palavra.toString();
        return p.equals(CHAR) || p.equals(ELSE) || p.equals(FALSE) || p.equals(TRUE) || p.equals(INT) || p.equals(FLOAT)
                || p.equals(BOOLEAN) || p.equals(IF) || p.equals(MAIN) || p.equals(OUT) || p.equals(PRINTF)
                || p.equals(RETURN) || p.equals(STATIC) || p.equals(VOID) || p.equals(WHILE);
    }

    public static int tipoPalavraChave(StringBuffer palavra) {
        String p = palavra.toString();
        if (p.equals(CHAR)) return Token.CHAR;
        if (p.equals(ELSE)) return Token.ELSE;
        if (p.equals(FALSE)) return Token.FALSE;
        if (p.equals(TRUE)) return Token.TRUE;
        if (p.equals(INT)) return Token.INT;
        if (p.equals(FLOAT)) return Token.FLOAT;
        if (p.equals(BOOLEAN)) return Token.BOOLEAN;
        if (p.equals(IF)) return Token.IF;
        if (p.equals(MAIN)) return Token.MAIN;
        if (p.equals(OUT)) return Token.OUT;
        if (p.equals(PRINTF)) return Token.PRINTF;
        if (p.equals(RETURN)) return Token.RETURN;
        if (p.equals(STATIC)) return Token.STATIC;
        if (p.equals(VOID)) return Token.VOID;
        return Token.WHILE;
    }
}