public class Aluno extends Pessoa implements Notificavel {

    private String curso;
    private double nota;

    public Aluno(String nome, String matricula, String email, String curso) {
        super(nome, matricula, email);
        this.curso = curso;
    }

    public String getCurso() {
        return curso;
    }

    public double getNota() {
        return nota;
    }

    // Validacao: a nota deve estar entre 0 e 10
    public void setNota(double nota) {
        if (Double.isNaN(nota) || nota < 0 || nota > 10) {
            throw new IllegalArgumentException("A nota deve estar entre 0 e 10.");
        }
        this.nota = nota;
    }

    public void solicitarMatricula() {
        System.out.println(" ");
        System.out.println("Matrícula solicitada com sucesso!");
    }

    @Override
    public void apresentarFuncao() {
        System.out.println("Sou aluno do curso " + curso);
    }

    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.println("Curso: " + curso);
        System.out.println("Nota: " + nota);
    }

    @Override
    public void notificar(String mensagem) {
        System.out.println("Notificação para o aluno " + getNome() + ": " + mensagem);
    }
}
