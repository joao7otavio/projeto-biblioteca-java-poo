package br.com.biblioteca.model;

public class Professor extends Usuario {

    public Professor(int id, String nome) {
        super(id,nome);
    }

    @Override
    public int calcularPrazoDevolucao() {
        return 30;
    }
}
