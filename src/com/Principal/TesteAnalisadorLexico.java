package com.Principal;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

import com.Auxiliares.AnalisadorLexico;
import com.Auxiliares.Token;
import com.Erro.LexerException;

/**
 * Classe principal de teste do analisador léxico.
 *
 * Lê um arquivo de entrada (Programa.lex),
 * executa o analisador e imprime todos os tokens reconhecidos.
 */
public class TesteAnalisadorLexico {

    public static void main(String[] args) {
        BufferedReader reader = null;

        try {
            // Caminho do arquivo de teste (na mesma pasta do projeto)
            reader = new BufferedReader(new FileReader("C:\\Users\\Samuel\\OneDrive\\Desktop\\analisadorLexico\\src\\com\\Principal\\Programa.lex"));

            // Instancia o analisador léxico
            AnalisadorLexico analisador = new AnalisadorLexico(reader);

            System.out.println("=== Iniciando Análise Léxica ===\n");

            // Lê tokens até o fim do arquivo
            Token token = analisador.pegarProximoToken();

            while (token.getTipo() != Token.EOF) {
                System.out.println(token);
                token = analisador.pegarProximoToken();
            }

            System.out.println("\n=== Fim da Análise Léxica ===");

        } catch (IOException e) {
            System.err.println("Erro ao ler o arquivo: " + e.getMessage());
        } catch (LexerException e) {
            System.err.println("Erro léxico: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Erro inesperado: " + e.getMessage());
        } finally {
            try {
                if (reader != null) reader.close();
            } catch (IOException e) {
                System.err.println("Erro ao fechar o arquivo.");
            }
        }
    }
}
