public abstract class Pessoa {

    private String nome;
    private String matricula;
    private String email;
    private Endereco endereco;

    public Pessoa(String nome, String matricula, String email) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome nao pode ser vazio.");
        }
        if (matricula == null || matricula.isBlank()) {
            throw new IllegalArgumentException("A matricula nao pode ser vazia.");
        }
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("O email informado e invalido.");
        }
        this.nome = nome;
        this.matricula = matricula;
        this.email = email;
    }

    public String getNome() {
        return nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public String getEmail() {
        return email;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    public void exibirDados() {
        System.out.println(" ");
        System.out.println("===============================");
        System.out.println("Nome:" + nome);
        System.out.println("Matrícula:" + matricula);
        System.out.println("Email:" + email);
        if (endereco != null) {
            System.out.println("Endereço: " + endereco);
        }
        System.out.println("===============================");
    }

    public abstract void apresentarFuncao();
}
