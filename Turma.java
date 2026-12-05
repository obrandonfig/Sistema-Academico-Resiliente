import java.util.ArrayList;
import java.util.List;

public class Turma {

    private String nome;
    private int capacidade;
    private List<Aluno> alunos = new ArrayList<>();

    public Turma(String nome, int capacidade) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome da turma nao pode ser vazio.");
        }
        if (capacidade <= 0) {
            throw new IllegalArgumentException("A capacidade deve ser maior que zero.");
        }
        this.nome = nome;
        this.capacidade = capacidade;
    }

    public String getNome() {
        return nome;
    }

    public int getCapacidade() {
        return capacidade;
    }

    public int getTotalAlunos() {
        return alunos.size();
    }

    // Validacao: sem duplicidade e sem ultrapassar a capacidade
    public void matricularAluno(Aluno aluno) {
        if (aluno == null) {
            throw new IllegalArgumentException("O aluno nao pode ser nulo.");
        }
        for (Aluno a : alunos) {
            if (a.getMatricula().equals(aluno.getMatricula())) {
                throw new IllegalStateException("O aluno ja esta matriculado nesta turma.");
            }
        }
        if (alunos.size() >= capacidade) {
            throw new TurmaLotadaException("A turma atingiu sua capacidade maxima.");
        }
        alunos.add(aluno);
    }
}
