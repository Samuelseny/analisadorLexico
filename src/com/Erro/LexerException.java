package com.Erro;

/**
 * Classe de exceção personalizada para erros léxicos.
 *
 * É lançada sempre que o analisador léxico encontra um caractere
 * ou sequência inválida durante a leitura do código-fonte.
 *
 * Exemplo: caractere inesperado, literal mal formado, comentário não fechado, etc.
 */
public class LexerException extends Exception {

    /**
     * Construtor padrão sem mensagem.
     */
    public LexerException() {
        super("Erro léxico encontrado.");
    }

    /**
     * Construtor que permite especificar uma mensagem personalizada.
     *
     * @param mensagem Texto explicando o tipo de erro léxico encontrado.
     */
    public LexerException(String mensagem) {
        super(mensagem);
    }
}
