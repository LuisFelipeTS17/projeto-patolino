package com.senac.model;

import java.time.LocalDate;

public class Autor {
    private final Long id;
    private final String nome;
    private final LocalDate dataNascimento;

    public Autor(Long id, String nome, LocalDate dataNascimento) {
        this.id = id;
        this.nome = nome;
        this.dataNascimento = dataNascimento;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }
}
