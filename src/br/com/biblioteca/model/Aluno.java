package br.com.biblioteca.model;

public class Aluno extends Usuario {

    public Aluno(int id, String nome) {
        super(id,nome);
    }

    @Override
    public int calcularPrazoDevolucao() {
        return 7;
    }
}
