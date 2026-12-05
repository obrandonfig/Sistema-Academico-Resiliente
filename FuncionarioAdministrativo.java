public class FuncionarioAdministrativo extends Pessoa {

    private String setor;
    private double salario;

    public FuncionarioAdministrativo(String nome, String matricula, String email, String setor, double salario) {
        super(nome, matricula, email);
        this.setor = setor;
        setSalario(salario);
    }

    public String getSetor() {
        return setor;
    }

    public double getSalario() {
        return salario;
    }

    // Validacao: o salario nao pode ser negativo
    public void setSalario(double salario) {
        if (Double.isNaN(salario) || salario < 0) {
            throw new IllegalArgumentException("O salario nao pode ser negativo.");
        }
        this.salario = salario;
    }

    public void realizarAtendimento() {
        System.out.println(" ");
        System.out.println("Atendimento realizado com sucesso!");
    }

    @Override
    public void apresentarFuncao() {
        System.out.println("Trabalho no setor " + setor);
    }

    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.println("Setor: " + setor);
        System.out.println("Salario: R$ " + String.format("%.2f", salario));
    }
}
