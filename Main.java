import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Aluno aluno = new Aluno(
            "Maria Silva",
            "2024001",
            "maria@email.com",
            "Analise e desenvolvimento de sistemas"
        );
        Professor professor = new Professor(
            "Joao Souza",
            "P001",
            "joao@email.com",
            "Matematica",
            40
        );

        FuncionarioAdministrativo funcionario = new FuncionarioAdministrativo(
            "Ana Costa",
            "F001",
            "ana@email.com",
            "Secretaria",
            3200.00
        );

        Pesquisador pesquisador = new Pesquisador(
            "Carlos Lima",
            "R001",
            "carlos@email.com",
            "Inteligência Artifical"
        );

        aluno.setEndereco(new Endereco("Rua das Flores", "123", "Ipatinga"));

        ArrayList<Pessoa> pessoas = new ArrayList<>();
        pessoas.add(aluno);
        pessoas.add(professor);
        pessoas.add(funcionario);
        pessoas.add(pesquisador);
        for (Pessoa p : pessoas) {
            p.exibirDados();
            p.apresentarFuncao();
        }

        ArrayList<Notificavel> notificaveis = new ArrayList<>();
        notificaveis.add(aluno);
        notificaveis.add(professor);
        notificaveis.add(pesquisador);

        System.out.println();
        for (Notificavel n : notificaveis) {
            n.notificar("Reunião amanhã às 10h");
        }

        aluno.solicitarMatricula();
        professor.registrarNota();
        funcionario.realizarAtendimento();

        // ===== Etapas 4 e 5: operacao invalida tratada com try/catch =====
        System.out.println();
        System.out.println("===== MATRICULA NA TURMA =====");
        Turma turma = new Turma("Turma de POO", 2);
        Aluno[] candidatos = {
            aluno,
            new Aluno("Bruno Alves", "2024002", "bruno@email.com", "ADS"),
            new Aluno("Carla Dias", "2024003", "carla@email.com", "ADS"),
            aluno
        };
        for (Aluno candidato : candidatos) {
            try {
                turma.matricularAluno(candidato);
                System.out.println("Matricula realizada com sucesso: " + candidato.getNome());
            } catch (TurmaLotadaException e) {
                System.out.println("Nao foi possivel realizar a matricula de "
                    + candidato.getNome() + ": " + e.getMessage());
            } catch (IllegalStateException e) {
                System.out.println("Nao foi possivel realizar a matricula de "
                    + candidato.getNome() + ": " + e.getMessage());
            }
        }

        // ===== Dados invalidos na criacao de objetos =====
        System.out.println();
        System.out.println("===== CRIACAO COM DADOS INVALIDOS =====");
        try {
            new Professor("Pedro Lima", "P002", "pedro@email.com", "Fisica", -10);
        } catch (IllegalArgumentException e) {
            System.out.println("Professor nao criado: " + e.getMessage());
        }
        try {
            new FuncionarioAdministrativo("Lucia Melo", "F002", "lucia@email.com", "RH", -500);
        } catch (IllegalArgumentException e) {
            System.out.println("Funcionario nao criado: " + e.getMessage());
        }
        try {
            new Aluno("Joana Reis", "", "joana@email.com", "ADS");
        } catch (IllegalArgumentException e) {
            System.out.println("Aluno nao criado: " + e.getMessage());
        }

        // ===== Casos de teste =====
        Testes.executar();

        // ===== Etapa 6: entrada numerica com Scanner =====
        System.out.println();
        System.out.println("===== ENTRADA DE NOTA =====");
        System.out.println("Teste com: 8.5, -3, 15 e dez (use ponto como separador decimal).");
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);

        boolean notaValida = false;
        while (!notaValida) {
            try {
                System.out.print("Informe a nota: ");
                double nota = entrada.nextDouble();
                aluno.setNota(nota);
                System.out.println("Nota registrada: " + aluno.getNota());
                notaValida = true;
            } catch (InputMismatchException e) {
                System.out.println("Entrada invalida. Informe um numero.");
                entrada.next(); // descarta o texto digitado
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            } catch (NoSuchElementException e) {
                System.out.println("Nenhuma entrada disponivel. Encerrando.");
                break;
            }
        }
        entrada.close();
    }
}
