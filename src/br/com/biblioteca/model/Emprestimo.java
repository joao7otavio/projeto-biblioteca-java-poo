package br.com.biblioteca.model;

import java.time.LocalDate;

public class Emprestimo {

    private Livro livro;
    private Usuario usuario;

    private LocalDate dataEmprestimo;
    private LocalDate dataDevolucaoPrevista;

    public Emprestimo(Livro livro, Usuario usuario) {
        this.livro = livro;
        this.usuario = usuario;

        this.dataEmprestimo = LocalDate.now();

        int prazoEmDias = usuario.calcularPrazoDevolucao();
        this.dataDevolucaoPrevista = this.dataEmprestimo.plusDays(prazoEmDias);
        this.livro.emprestar();
    }

    public Livro getLivro() {
        return livro;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public LocalDate getDataEmprestimo() {
        return dataEmprestimo;
    }

    public LocalDate getDataDevolucaoPrevista() {
        return dataDevolucaoPrevista;
    }

}
