package com.Auxiliares;

public class Token {

    // ============================
    // Constantes dos tipos básicos
    // ============================
    public static final int ID = 1;
    public static final int LITERALNUMERICO = 2;
    public static final int LITERALCHAR = 3;
    public static final int LITERALSTRING = 4;
    public static final int RELOP = 5;
    public static final int OP = 6;
    public static final int LOG = 7;
    public static final int AT = 8;
    public static final int PONTUACAO = 9;
    public static final int EOF = 100;

    // ============================
    // Literais e palavras-chave
    // ============================
    public static final int IF = 10;
    public static final int ELSE = 11;
    public static final int WHILE = 12;
    public static final int FOR = 13;
    public static final int INT = 14;
    public static final int FLOAT = 15;
    public static final int CHAR = 16;
    public static final int STRING = 17;
    public static final int BOOLEAN = 18;
    public static final int TRUE = 19;
    public static final int FALSE = 20;
    public static final int VOID = 21;
    public static final int RETURN = 22;
    public static final int MAIN = 23;

    // ============================
    // Operadores Aritméticos
    // ============================
    public static final int AD = 24;  // +
    public static final int SUB = 25; // -
    public static final int MUL = 26; // *
    public static final int DIV = 27; // /
    public static final int MOD = 28; // %

    // ============================
    // Operadores Relacionais
    // ============================
    public static final int LT = 29;  // <
    public static final int GT = 30;  // >
    public static final int LE = 31;  // <=
    public static final int GE = 32;  // >=
    public static final int EQ = 33;  // ==
    public static final int NE = 34;  // NOVO: !=

    // ============================
    // Operadores Lógicos
    // ============================
    public static final int AND = 35; // NOVO: &&
    public static final int OR  = 36; // NOVO: ||

    // ============================
    // Atribuição e Pontuação
    // ============================
    public static final int ATR = 37; // =
    public static final int PV = 38;  // ;
    public static final int VG = 39;  // ,
    public static final int AP = 40;  // (
    public static final int FP = 41;  // )
    public static final int AC = 42;  // {
    public static final int FC = 43;  // }

    // ============================
    // NOVOS OPERADORES E LITERAIS
    // ============================
    public static final int EXP = 44;         // NOVO: ** ou ^
    public static final int SHIFT_LEFT = 45;  // NOVO: <<
    public static final int SHIFT_RIGHT = 46; // NOVO: >>
    public static final int LITERALFLOAT = 47; // NOVO: floats ex: 3.14

    // ============================
    // Atributos
    // ============================
    private int tipo;
    private Object valor;

    public Token(int tipo, Object valor) {
        this.tipo = tipo;
        this.valor = valor;
    }

    public int getTipo() {
        return tipo;
    }

    public Object getValor() {
        return valor;
    }

    public static Token EOF() {
        return new Token(EOF, null);
    }

    @Override
    public String toString() {
        return "Token[" + tipoToString(tipo) + (valor != null ? ", " + valor : "") + "]";
    }

    // ============================
    // Representação textual dos tokens
    // ============================
    public static String tipoToString(int token) {
        switch (token) {

            // Tipos básicos
            case ID: return "identificador";
            case LITERALNUMERICO: return "literalNumerico";
            case LITERALCHAR: return "literalChar";
            case LITERALSTRING: return "literalString";
            case LITERALFLOAT: return "literalFloat"; // NOVO

            // Palavras-chave
            case IF: return "if";
            case ELSE: return "else";
            case WHILE: return "while";
            case FOR: return "for";
            case INT: return "int";
            case FLOAT: return "float";
            case CHAR: return "char";
            case STRING: return "string";
            case BOOLEAN: return "boolean";
            case TRUE: return "true";
            case FALSE: return "false";
            case VOID: return "void";
            case RETURN: return "return";
            case MAIN: return "main";

            // Operadores aritméticos
            case AD: return "op_adicao";
            case SUB: return "op_subtracao";
            case MUL: return "op_multiplicacao";
            case DIV: return "op_divisao";
            case MOD: return "op_modulo";
            case EXP: return "op_exponenciacao"; // NOVO

            // Operadores relacionais
            case LT: return "op_menor";
            case GT: return "op_maior";
            case LE: return "op_menor_igual";
            case GE: return "op_maior_igual";
            case EQ: return "op_igual";
            case NE: return "op_diferente"; // NOVO

            // Operadores lógicos
            case AND: return "op_and"; // NOVO
            case OR: return "op_or";   // NOVO

            // Operadores de shift
            case SHIFT_LEFT: return "op_shift_left";   // NOVO
            case SHIFT_RIGHT: return "op_shift_right"; // NOVO

            // Atribuição e pontuação
            case ATR: return "atribuição";
            case PV: return "ponto_virgula";
            case VG: return "virgula";
            case AP: return "abre_parenteses";
            case FP: return "fecha_parenteses";
            case AC: return "abre_chave";
            case FC: return "fecha_chave";

            // Outros
            case EOF: return "fim_arquivo";

            default: return "token_desconhecido(" + token + ")";
        }
    }
}
