package biblioteca;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();

        // Cadastrar usuários
        Usuario aluno = new Aluno("A001", "Maria", "Engenharia");
        Usuario professor = new Professor("P001", "Carlos", "Matemática");

        biblioteca.cadastrarUsuario(aluno);
        biblioteca.cadastrarUsuario(professor);

        // Cadastrar livros
        Livro livro1 = new Livro("Java Básico", "José Silva", 2015, 3);
        Livro livro2 = new Livro("Estruturas de Dados", "Ana Paula", 2018, 2);

        biblioteca.cadastrarLivro(livro1);
        biblioteca.cadastrarLivro(livro2);

        // Realizar empréstimos
        biblioteca.realizarEmprestimo("A001", "Java Básico", LocalDate.now());
        biblioteca.realizarEmprestimo("P001", "Estruturas de Dados", LocalDate.now());

        // Listar empréstimos em andamento
        biblioteca.listarEmprestimosEmAndamento();

        // Registrar devolução do primeiro empréstimo
        biblioteca.registrarDevolucao(1, LocalDate.now().plusDays(5));

        // Listar novamente para ver a atualização
        biblioteca.listarEmprestimosEmAndamento();
    }
}
