package com.senac.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Biblioteca {
    private final List<Livro> livros = new ArrayList<>();
    private final List<Autor> autores = new ArrayList<>();
    private final List<Emprestimo> emprestimos = new ArrayList<>();
    private long proximoIdEmprestimo = 1L;

    public Biblioteca() {
        carregarDadosIniciais();
    }

    private void carregarDadosIniciais() {
        Autor machado = new Autor(1L, "Machado de Assis", LocalDate.of(1839, 6, 21));
        Autor clarice = new Autor(2L, "Clarice Lispector", LocalDate.of(1920, 12, 10));
        Autor jorge = new Autor(3L, "Jorge Amado", LocalDate.of(1912, 8, 10));

        autores.add(machado);
        autores.add(clarice);
        autores.add(jorge);

        livros.add(new Livro(1L, "Dom Casmurro", machado, true, LocalDateTime.now(), LocalDateTime.now()));
        livros.add(new Livro(2L, "Memórias Póstumas de Brás Cubas", machado, true, LocalDateTime.now(), LocalDateTime.now()));
        livros.add(new Livro(3L, "A Hora da Estrela", clarice, true, LocalDateTime.now(), LocalDateTime.now()));
        livros.add(new Livro(4L, "Capitães da Areia", jorge, true, LocalDateTime.now(), LocalDateTime.now()));
    }

    public List<Livro> listarLivrosDisponiveis() {
        List<Livro> disponiveis = new ArrayList<>();
        for (Livro livro : livros) {
            if (livro.isDisponivel()) {
                disponiveis.add(livro);
            }
        }
        return disponiveis;
    }

    public Optional<Livro> buscarLivroDisponivelPorId(Long id) {
        for (Livro livro : livros) {
            if (livro.getId().equals(id) && livro.isDisponivel()) {
                return Optional.of(livro);
            }
        }
        return Optional.empty();
    }

    public Emprestimo emprestarLivro(Livro livro, String nomeCliente) {
        livro.marcarComoIndisponivel();
        Emprestimo emprestimo = new Emprestimo(
                proximoIdEmprestimo++,
                livro,
                nomeCliente,
                LocalDateTime.now(),
                null
        );
        emprestimos.add(emprestimo);
        return emprestimo;
    }

    public List<Autor> getAutores() {
        return autores;
    }

    public List<Livro> getLivros() {
        return livros;
    }

    public List<Emprestimo> getEmprestimos() {
        return emprestimos;
    }
}
