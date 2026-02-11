package com.senac.model;

import java.time.LocalDateTime;

public class Livro {
    private final Long id;
    private final String titulo;
    private final Autor autor;
    private boolean disponivel;
    private final LocalDateTime dataCadastro;
    private LocalDateTime dataAtualizacao;

    public Livro(Long id, String titulo, Autor autor, boolean disponivel, LocalDateTime dataCadastro, LocalDateTime dataAtualizacao) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.disponivel = disponivel;
        this.dataCadastro = dataCadastro;
        this.dataAtualizacao = dataAtualizacao;
    }

    public Long getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public Autor getAutor() {
        return autor;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public LocalDateTime getDataCadastro() {
        return dataCadastro;
    }

    public LocalDateTime getDataAtualizacao() {
        return dataAtualizacao;
    }

    public void marcarComoIndisponivel() {
        this.disponivel = false;
        this.dataAtualizacao = LocalDateTime.now();
    }
}
