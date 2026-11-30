package ui;

import java.io.Console;
import java.io.PrintStream;
import java.nio.charset.Charset;

import repositorio.ColaboradorRepositorio;
import repositorio.RepositorioException;

/** Ponto de entrada do sistema: abre o banco e inicia o menu. */
public class Main {

    private static final String URL_BANCO = "jdbc:sqlite:folha_pagamento.db";

    /**
     * Inicia o sistema.
     * @param args não utilizado
     */
    public static void main(String[] args) {
        try (ColaboradorRepositorio repositorio = new ColaboradorRepositorio(URL_BANCO)) {
            Console console = System.console();
            Charset charset = console != null ? console.charset() : Charset.defaultCharset();
            PrintStream saida = new PrintStream(System.out, true, charset);
            new Menu(repositorio, System.in, saida, charset).executar();
        } catch (RepositorioException e) {
            System.err.println("Erro: " + e.getMessage());
        }
    }
}
