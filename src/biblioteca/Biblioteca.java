package biblioteca;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private List<Usuario> usuarios;
    private List<Livro> livros;
    private List<Emprestimo> emprestimos;
    private int proxIdEmprestimo;

    public Biblioteca() {
        usuarios = new ArrayList<>();
        livros = new ArrayList<>();
        emprestimos = new ArrayList<>();
        proxIdEmprestimo = 1;
    }

    // Cadastrar usuário
    public void cadastrarUsuario(Usuario usuario) {
        usuarios.add(usuario);
        System.out.println("Usuário cadastrado: " + usuario.getNome());
    }

    // Cadastrar livro
    public void cadastrarLivro(Livro livro) {
        livros.add(livro);
        System.out.println("Livro cadastrado: " + livro.getTitulo());
    }

    // Buscar livro pelo título (simplificado)
    public Livro buscarLivro(String titulo) {
        for (Livro livro : livros) {
            if (livro.getTitulo().equalsIgnoreCase(titulo)) {
                return livro;
            }
        }
        return null;
    }

    // Buscar usuário pela matrícula (simplificado)
    public Usuario buscarUsuario(String matricula) {
        for (Usuario usuario : usuarios) {
            if (usuario.getMatricula().equalsIgnoreCase(matricula)) {
                return usuario;
            }
        }
        return null;
    }

    // Realizar empréstimo
    public void realizarEmprestimo(String matricula, String titulo, LocalDate dataEmprestimo) {
        Usuario usuario = buscarUsuario(matricula);
        Livro livro = buscarLivro(titulo);

        if (usuario == null) {
            System.out.println("Usuário não encontrado.");
            return;
        }

        if (livro == null) {
            System.out.println("Livro não encontrado.");
            return;
        }

        if (livro.getQuantidade() == 0) {
            System.out.println("Livro indisponível para empréstimo.");
            return;
        }

        // Criar empréstimo
        Emprestimo emprestimo = new Emprestimo(proxIdEmprestimo++, usuario, livro, dataEmprestimo);
        emprestimos.add(emprestimo);

        // Atualizar estoque
        livro.setQuantidade(livro.getQuantidade() - 1);

        System.out.println("Empréstimo realizado para " + usuario.getNome() + " do livro: " + livro.getTitulo());
        System.out.println("Data prevista para devolução: " + emprestimo.getDataPrevista());
    }

    // Registrar devolução
    public void registrarDevolucao(int idEmprestimo, LocalDate dataDevolucao) {
        for (Emprestimo e : emprestimos) {
            if (e.getId() == idEmprestimo && !e.estaDevolvido()) {
                e.setDataDevolucao(dataDevolucao);
                Livro livro = e.getLivro();
                livro.setQuantidade(livro.getQuantidade() + 1);
                System.out.println("Devolução registrada para o empréstimo id " + idEmprestimo);
                return;
            }
        }
        System.out.println("Empréstimo não encontrado ou já devolvido.");
    }

    // Listar empréstimos em andamento
    public void listarEmprestimosEmAndamento() {
        System.out.println("Empréstimos em andamento:");
        for (Emprestimo e : emprestimos) {
            if (!e.estaDevolvido()) {
                System.out.println("ID: " + e.getId() + ", Usuário: " + e.getUsuario().getNome() +
                        ", Livro: " + e.getLivro().getTitulo() + ", Data Prevista: " + e.getDataPrevista());
            }
        }
    }
}
