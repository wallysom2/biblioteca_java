package biblioteca;

public class Aluno extends Usuario {

    public Aluno(String matricula, String nome, String curso) {
        super(matricula, nome, curso);
    }

    @Override
    public int getPrazoDias() {
        return 7;
    }
}
