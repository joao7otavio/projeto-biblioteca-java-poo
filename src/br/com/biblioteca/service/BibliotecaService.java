package br.com.biblioteca.service;

import br.com.biblioteca.model.Emprestimo;
import br.com.biblioteca.model.Livro;
import br.com.biblioteca.model.Usuario;

import java.util.ArrayList;
import java.util.List;

public class BibliotecaService {

    private List<Livro> catalogoDeLivros;
    private List<Usuario> listaDeUsuarios;
    private List<Emprestimo> emprestimosAtivos;

    public BibliotecaService() {
        this.catalogoDeLivros = new ArrayList<>();
        this.listaDeUsuarios = new ArrayList<>();
        this.emprestimosAtivos = new ArrayList<>();
    }

    public void cadastrarLivro(Livro livro) {
        this.catalogoDeLivros.add(livro);
        System.out.println("Livro cadastrado: " + livro.getTitulo());
    }


    public void cadastrarUsuario(Usuario usuario) {
        this.listaDeUsuarios.add(usuario);
        System.out.println("Usuário cadastrado: " + usuario.getNome());
    }

    public void realizarEmprestimo(int idLivro, int idUsuario) {
        try {
            Livro livroParaEmprestar = buscarLivroPorId(idLivro);

            Usuario usuarioQueEmpresta = buscarUsuarioPorId(idUsuario);

            if (!livroParaEmprestar.isDisponivel()) {
                throw new Exception("ERRO: O livro '" + livroParaEmprestar.getTitulo() + "' já está emprestado.");
            }

            Emprestimo novoEmprestimo = new Emprestimo(livroParaEmprestar, usuarioQueEmpresta);

            this.emprestimosAtivos.add(novoEmprestimo);

            System.out.println("SUCESSO: Emprestimo realizado!");
            System.out.println("Livro: " + novoEmprestimo.getLivro().getTitulo());
            System.out.println("Usuário: " + novoEmprestimo.getUsuario().getNome());
            System.out.println("Devolver até: " + novoEmprestimo.getDataDevolucaoPrevista());

        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    public void realizarDevolucao(int idLivro) {
        try {
            Livro livroDevolvido = buscarLivroPorId(idLivro);
            Emprestimo emprestimoParaEncerrar = null;
            for (Emprestimo emprestimo : emprestimosAtivos) {
                if (emprestimo.getLivro().getIdLivro() == idLivro) {
                    emprestimoParaEncerrar = emprestimo;
                    break;
                }
            }
            if (emprestimoParaEncerrar == null) {
                throw new Exception("ERRO: Este livro não consta como emprestado.");
            }

            emprestimoParaEncerrar.getLivro().devolver();
            this.emprestimosAtivos.remove(emprestimoParaEncerrar);

            System.out.println("SUCESSO: Livro '" + livroDevolvido.getTitulo() + "' devolvido.");
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    private Livro buscarLivroPorId(int idLivro) throws Exception {
        for (Livro livro : catalogoDeLivros) {
            if (livro.getIdLivro() == idLivro) {
                return livro;
            }
        }
        throw new Exception("ERRO: Livro com ID " + idLivro + " não encontrado.");

    }

    private Usuario buscarUsuarioPorId(int idUsuario) throws Exception {
        // Percorre a lista "listaDeUsuarios"
        for (Usuario usuario : listaDeUsuarios) {
            if (usuario.getId() == idUsuario) {
                return usuario; // Encontrou
            }
        }
        // Se o loop terminar e não encontrar, lança o erro
        throw new Exception("ERRO: Usuário com ID " + idUsuario + " não encontrado.");
    }
}