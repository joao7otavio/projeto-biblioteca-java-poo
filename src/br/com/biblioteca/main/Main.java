package br.com.biblioteca.main;

import br.com.biblioteca.model.Aluno;
import br.com.biblioteca.model.Livro;
import br.com.biblioteca.model.Professor;

import br.com.biblioteca.service.BibliotecaService;

public class Main {

    public static void main(String[] args) {

        System.out.println("--- 📚 Iniciando Sistema da Biblioteca ---");

        BibliotecaService biblioteca = new BibliotecaService();

        Aluno alunoJoao = new Aluno(101, "João Otávio (Aluno)");
        Professor profMarcos = new Professor(202, "Prof. Marcos (Professor)");

        biblioteca.cadastrarUsuario(alunoJoao);
        biblioteca.cadastrarUsuario(profMarcos);

        Livro livroJava = new Livro(1, "Java: Como Programar", "Deitel");
        Livro livroPython = new Livro(2, "Pense em Python", "Allen B. Downey");

        biblioteca.cadastrarLivro(livroJava);
        biblioteca.cadastrarLivro(livroPython);

        System.out.println("\n--- 1. Teste de Empréstimo (Polimorfismo: Aluno) ---");

        biblioteca.realizarEmprestimo(1, 101);

        System.out.println("\n--- 2. Teste de Exceção (Livro já emprestado) ---");

        biblioteca.realizarEmprestimo(1, 202);

        System.out.println("\n--- 3. Teste de Empréstimo (Polimorfismo: Professor) ---");

        biblioteca.realizarEmprestimo(2, 202);

        System.out.println("\n--- 4. Teste de Devolução ---");

        biblioteca.realizarDevolucao(1);

        System.out.println("\n--- 5. Teste de Empréstimo (Após devolução) ---");

        biblioteca.realizarEmprestimo(1, 202);

        System.out.println("\n--- 6. Teste de Exceção (Livro inexistente) ---");

        biblioteca.realizarEmprestimo(99, 101);

        System.out.println("\n--- ✅ Testes finalizados ---");
    }
}