package com.senac.service;

import com.senac.model.Biblioteca;
import com.senac.model.Emprestimo;
import com.senac.model.Livro;

import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.Scanner;

public class BibliotecaConsoleApp {
    private final Biblioteca biblioteca;
    private final Scanner scanner;

    public BibliotecaConsoleApp() {
        this.biblioteca = new Biblioteca();
        this.scanner = new Scanner(System.in);
    }

    public void iniciar() {
        while (true) {
            System.out.print("Deseja ver a lista de livros disponíveis? (SIM/NÃO): ");
            String resposta = scanner.nextLine().trim().toUpperCase(Locale.ROOT);

            if ("NÃO".equals(resposta) || "NAO".equals(resposta)) {
                exibirDespedida();
                return;
            }

            if (!"SIM".equals(resposta)) {
                System.out.println("Resposta inválida. Digite apenas SIM ou NÃO.");
                continue;
            }

            List<Livro> livrosDisponiveis = biblioteca.listarLivrosDisponiveis();
            if (livrosDisponiveis.isEmpty()) {
                System.out.println("Não há livros disponíveis para empréstimo no momento.");
                exibirDespedida();
                return;
            }

            System.out.println("\nLivros disponíveis:");
            for (Livro livro : livrosDisponiveis) {
                System.out.printf("ID: %d | Título: %s | Autor: %s%n",
                        livro.getId(), livro.getTitulo(), livro.getAutor().getNome());
            }

            Long idLivroEscolhido = solicitarIdLivro();
            Optional<Livro> livroOpt = biblioteca.buscarLivroDisponivelPorId(idLivroEscolhido);
            if (livroOpt.isEmpty()) {
                System.out.println("Livro não encontrado ou indisponível.");
                exibirDespedida();
                return;
            }

            System.out.print("Informe o seu nome para registrar o empréstimo: ");
            String nomeCliente = scanner.nextLine().trim();

            Emprestimo emprestimo = biblioteca.emprestarLivro(livroOpt.get(), nomeCliente);
            System.out.printf("Empréstimo realizado com sucesso! Livro '%s' emprestado para %s.%n",
                    emprestimo.getLivro().getTitulo(), emprestimo.getNomeCliente());

            exibirDespedida();
            return;
        }
    }

    private Long solicitarIdLivro() {
        while (true) {
            System.out.print("Digite o ID do livro que deseja emprestar: ");
            String entrada = scanner.nextLine().trim();
            try {
                return Long.parseLong(entrada);
            } catch (NumberFormatException e) {
                System.out.println("ID inválido. Digite apenas números.");
            }
        }
    }

    private void exibirDespedida() {
        System.out.println("Obrigado por usar o sistema da biblioteca. Até logo!");
    }
}
