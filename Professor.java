public class Professor extends Pessoa implements Notificavel {

    private String area;
    private int cargaHoraria;

    public Professor(String nome, String matricula, String email, String area, int cargaHoraria) {
        super(nome, matricula, email);
        this.area = area;
        setCargaHoraria(cargaHoraria);
    }

    public String getArea() {
        return area;
    }

    public int getCargaHoraria() {
        return cargaHoraria;
    }

    // Validacao: a carga horaria deve ser maior que zero
    public void setCargaHoraria(int cargaHoraria) {
        if (cargaHoraria <= 0) {
            throw new IllegalArgumentException("A carga horaria deve ser maior que zero.");
        }
        this.cargaHoraria = cargaHoraria;
    }

    public void registrarNota() {
        System.out.println(" ");
        System.out.println("Nota registrada com sucesso!");
    }

    @Override
    public void apresentarFuncao() {
        System.out.println("Sou professor da area " + area);
    }

    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.println("Area: " + area);
        System.out.println("Carga horaria: " + cargaHoraria + "h");
    }

    @Override
    public void notificar(String mensagem) {
        System.out.println("Notificacao para o professor " + getNome() + ": " + mensagem);
    }
}
