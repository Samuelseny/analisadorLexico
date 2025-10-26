package com.Auxiliares;

import java.io.BufferedReader;
import java.io.IOException;

import com.Erro.LexerException;

public class AnalisadorLexico {

    // Atributos (compatíveis com a base original)
    private BufferedReader reader;
    private int estado;
    private int buffer;
    private boolean bufferValid = false;

    public AnalisadorLexico(BufferedReader reader) {
        this.reader = reader;
    }

    public Token pegarProximoToken() throws IOException, LexerException {

        boolean feito = false;
        int tipoAtual = Token.EOF;
        Object valorAtual = null;
        StringBuffer sBuffer = null;

        estado = 0;

        while (!feito) {

            int caractere = pegardoBuffer();

            // ignora brancos iniciais
            if (Character.isWhitespace(caractere) && tipoAtual == Token.EOF) {
                continue;
            }

            // EOF
            if (caractere == -1 && tipoAtual == Token.EOF) {
                return new Token(Token.EOF, null);
            }

            switch (estado) {

                // Estado inicial: decide o que reconhecer
                case 0: {

                    // Identificador ou palavra-chave
                    if (Character.isLetter(caractere) || caractere == '_') {
                        estado = 36;
                        tipoAtual = Token.ID;
                        sBuffer = new StringBuffer();
                        sBuffer.append((char) caractere);
                        break;
                    }

                    // Número (inteiro ou float – ver estado 39)
                    if (Character.isDigit(caractere)) {
                        estado = 39; // fluxo numérico
                        sBuffer = new StringBuffer();
                        sBuffer.append((char) caractere);
                        break;
                    }

                    // Strings
                    if (caractere == '"') {
                        // Lê até próxima aspa (sem alterar lógica clássica)
                        sBuffer = new StringBuffer();
                        int c = pegardoBuffer();
                        while (c != -1 && c != '"') {
                            // escapes simples
                            if (c == '\\') {
                                int e = pegardoBuffer();
                                if (e == 'n') sBuffer.append('\n');
                                else if (e == 't') sBuffer.append('\t');
                                else if (e == 'r') sBuffer.append('\r');
                                else if (e == '\\') sBuffer.append('\\');
                                else if (e == '"') sBuffer.append('"');
                                else sBuffer.append((char) e);
                                c = pegardoBuffer();
                                continue;
                            }
                            sBuffer.append((char) c);
                            c = pegardoBuffer();
                        }
                        if (c != '"') throw new LexerException("Erro Léxico: string não finalizada");
                        tipoAtual = Token.LITERALSTRING;
                        valorAtual = sBuffer.toString();
                        feito = true;
                        break;
                    }

                    // Char literal
                    if (caractere == '\'') {
                        int c = pegardoBuffer();
                        if (c == -1) throw new LexerException("Erro Léxico: char vazio");
                        char ch;
                        if (c == '\\') {
                            int e = pegardoBuffer();
                            if (e == 'n') ch = '\n';
                            else if (e == 't') ch = '\t';
                            else if (e == 'r') ch = '\r';
                            else if (e == '\\') ch = '\\';
                            else if (e == '\'') ch = '\'';
                            else ch = (char) e;
                        } else {
                            ch = (char) c;
                        }
                        int fecha = pegardoBuffer();
                        if (fecha != '\'') throw new LexerException("Erro Léxico: char não finalizado");
                        tipoAtual = Token.LITERALCHAR;
                        valorAtual = Character.valueOf(ch);
                        feito = true;
                        break;
                    }

                    // Comentários e divisão
                    if (caractere == '/') {
                        int prox = pegardoBuffer();
                        if (prox == '/') {
                            // comentário de linha
                            int c = pegardoBuffer();
                            while (c != -1 && c != '\n') c = pegardoBuffer();
                            estado = 0;
                            break;
                        } else if (prox == '*') {
                            // comentário de bloco
                            int prev = 0;
                            int c = pegardoBuffer();
                            while (c != -1) {
                                if (prev == '*' && c == '/') break;
                                prev = c;
                                c = pegardoBuffer();
                            }
                            if (c == -1) throw new LexerException("Erro Léxico: comentário de bloco não finalizado");
                            estado = 0;
                            break;
                        } else {
                            // operador DIV
                            retoneparaBuffer(prox);
                            tipoAtual = Token.OP;
                            valorAtual = Integer.valueOf(Token.DIV);
                            feito = true;
                            break;
                        }
                    }

                    // ===========================
                    // OPERADORES E PONTUAÇÕES
                    // ===========================

                    // NOVO: exponenciação ** e ^ (EXP)
                    if (caractere == '*') {
                        int prox = pegardoBuffer();
                        if (prox == '*') { // NOVO
                            tipoAtual = Token.OP;
                            valorAtual = Integer.valueOf(Token.EXP); // NOVO
                            feito = true;
                        } else {
                            retoneparaBuffer(prox);
                            tipoAtual = Token.OP;
                            valorAtual = Integer.valueOf(Token.MUL);
                            feito = true;
                        }
                        break;
                    }

                    // NOVO: ^ como exponenciação alternativa
                    if (caractere == '^') { // NOVO
                        tipoAtual = Token.OP;
                        valorAtual = Integer.valueOf(Token.EXP); // NOVO
                        feito = true;
                        break;
                    }

                    // Atribuição e igualdade
                    if (caractere == '=') {
                        int prox = pegardoBuffer();
                        if (prox == '=') {
                            tipoAtual = Token.RELOP;
                            valorAtual = Integer.valueOf(Token.EQ);
                        } else {
                            retoneparaBuffer(prox);
                            tipoAtual = Token.AT;
                            valorAtual = Integer.valueOf(Token.ATR);
                        }
                        feito = true;
                        break;
                    }

                    // NOVO: diferente !=
                    if (caractere == '!') { // NOVO
                        int prox = pegardoBuffer();
                        if (prox == '=') {
                            tipoAtual = Token.RELOP;
                            valorAtual = Integer.valueOf(Token.NE); // NOVO
                            feito = true;
                        } else {
                            throw new LexerException("Erro Léxico: caractere '!' isolado");
                        }
                        break;
                    }

                    // NOVO: && (AND lógico)
                    if (caractere == '&') { // NOVO
                        int prox = pegardoBuffer();
                        if (prox == '&') {
                            tipoAtual = Token.LOG;
                            valorAtual = Integer.valueOf(Token.AND); // NOVO
                            feito = true;
                        } else {
                            throw new LexerException("Erro Léxico: caractere '&' isolado");
                        }
                        break;
                    }

                    // NOVO: || (OR lógico)
                    if (caractere == '|') { // NOVO
                        int prox = pegardoBuffer();
                        if (prox == '|') {
                            tipoAtual = Token.LOG;
                            valorAtual = Integer.valueOf(Token.OR); // NOVO
                            feito = true;
                        } else {
                            throw new LexerException("Erro Léxico: caractere '|' isolado");
                        }
                        break;
                    }

                    // NOVO: << e <= e <
                    if (caractere == '<') { // NOVO
                        int prox = pegardoBuffer();
                        if (prox == '<') {
                            tipoAtual = Token.OP;
                            valorAtual = Integer.valueOf(Token.SHIFT_LEFT); // NOVO
                        } else if (prox == '=') {
                            tipoAtual = Token.RELOP;
                            valorAtual = Integer.valueOf(Token.LE);
                        } else {
                            retoneparaBuffer(prox);
                            tipoAtual = Token.RELOP;
                            valorAtual = Integer.valueOf(Token.LT);
                        }
                        feito = true;
                        break;
                    }

                    // NOVO: >> e >= e >
                    if (caractere == '>') { // NOVO
                        int prox = pegardoBuffer();
                        if (prox == '>') {
                            tipoAtual = Token.OP;
                            valorAtual = Integer.valueOf(Token.SHIFT_RIGHT); // NOVO
                        } else if (prox == '=') {
                            tipoAtual = Token.RELOP;
                            valorAtual = Integer.valueOf(Token.GE);
                        } else {
                            retoneparaBuffer(prox);
                            tipoAtual = Token.RELOP;
                            valorAtual = Integer.valueOf(Token.GT);
                        }
                        feito = true;
                        break;
                    }

                    // Aritméticos simples
                    if (caractere == '+') {
                        tipoAtual = Token.OP;
                        valorAtual = Integer.valueOf(Token.AD);
                        feito = true;
                        break;
                    }
                    if (caractere == '-') {
                        tipoAtual = Token.OP;
                        valorAtual = Integer.valueOf(Token.SUB);
                        feito = true;
                        break;
                    }

                    // Pontuação comum
                    if (caractere == ',') {
                        tipoAtual = Token.PONTUACAO;
                        valorAtual = Integer.valueOf(Token.VG);
                        feito = true;
                        break;
                    }
                    if (caractere == ';') {
                        tipoAtual = Token.PONTUACAO;
                        valorAtual = Integer.valueOf(Token.PV);
                        feito = true;
                        break;
                    }
                    if (caractere == '(') {
                        tipoAtual = Token.PONTUACAO;
                        valorAtual = Integer.valueOf(Token.AP);
                        feito = true;
                        break;
                    }
                    if (caractere == ')') {
                        tipoAtual = Token.PONTUACAO;
                        valorAtual = Integer.valueOf(Token.FP);
                        feito = true;
                        break;
                    }
                    if (caractere == '{') {
                        tipoAtual = Token.PONTUACAO;
                        valorAtual = Integer.valueOf(Token.AC);
                        feito = true;
                        break;
                    }
                    if (caractere == '}') {
                        tipoAtual = Token.PONTUACAO;
                        valorAtual = Integer.valueOf(Token.FC);
                        feito = true;
                        break;
                    }

                    // Caso não se encaixe, tenta próximos estados padrão
                    retoneparaBuffer(caractere);
                    estado = getProximoEstado();
                } break;

                // Estado 36: continua identificador
                case 36: {
                    int c = caractere;
                    if (Character.isLetterOrDigit(c) || c == '_') {
                        sBuffer.append((char) c);
                    } else {
                        retoneparaBuffer(c);
                        if (PalavrasChave.isPalavraChave(sBuffer)) {
                            tipoAtual = PalavrasChave.tipoPalavraChave(sBuffer); // inclui true/false
                            valorAtual = null;
                        } else {
                            tipoAtual = Token.ID;
                            valorAtual = sBuffer.toString();
                        }
                        feito = true;
                    }
                } break;

                // Estado 39: número (inteiro ou float)
                case 39: {
                    int c = caractere;
                    if (Character.isDigit(c)) {
                        sBuffer.append((char) c);
                    } else if (c == '.') {
                        // NOVO: literalFloat
                        sBuffer.append('.');
                        int d = pegardoBuffer();
                        if (!Character.isDigit(d)) {
                            throw new LexerException("Erro Léxico: ponto sem dígitos em literal numérico");
                        }
                        while (Character.isDigit(d)) {
                            sBuffer.append((char) d);
                            d = pegardoBuffer();
                        }
                        retoneparaBuffer(d);
                        tipoAtual = Token.LITERALFLOAT;             // NOVO
                        valorAtual = new Float(sBuffer.toString()); // NOVO
                        feito = true;
                    } else {
                        retoneparaBuffer(c);
                        tipoAtual = Token.LITERALNUMERICO;
                        valorAtual = new Integer(sBuffer.toString());
                        feito = true;
                    }
                } break;

                default: {
                    throw new Error("Estado não esperado!!!");
                }
            }
        }

        return new Token(tipoAtual, valorAtual);
    }

    // =========================
    // Utilidades de leitura
    // =========================

    private int pegardoBuffer() throws IOException {
        if (bufferValid) {
            bufferValid = false;
            return buffer;
        }
        return reader.read();
    }

    private void retoneparaBuffer(int c) {
        if (bufferValid) {
            throw new Error("Buffer cheio!!");
        }
        buffer = c;
        bufferValid = true;
    }

    // Mantido como fallback de transição (compatível com base didática)
    private int getProximoEstado() throws LexerException {
        int resultado;
        switch (estado) {
            case 0:  resultado = 36; break; // tenta
            case 36: resultado = 39; break; // tenta número
            case 39: resultado = 0;  break; // volta para decidir próximo
            default: throw new LexerException("Erro Léxico: impossível reconhecer token");
        }
        return resultado;
    }
}