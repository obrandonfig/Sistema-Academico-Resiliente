import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

public class Testes {

    private static int passou = 0;
    private static int falhou = 0;

    public static void executar() {
        System.out.println();
        System.out.println("===== CASOS DE TESTE =====");

        Aluno aluno = new Aluno("Maria Silva", "2024001", "maria@email.com", "ADS");

        esperarSucesso("1 Normal: nota = 8", () -> aluno.setNota(8));

        esperarSucesso("2 Fronteira: nota = 10", () -> aluno.setNota(10));
        esperarSucesso("3 Fronteira: nota = 0", () -> aluno.setNota(0));

        esperarExcecao("4 Invalido: nota = -1", IllegalArgumentException.class, () -> aluno.setNota(-1));
        esperarExcecao("5 Invalido: nota = 15", IllegalArgumentException.class, () -> aluno.setNota(15));

        esperarExcecao("6 Tipo invalido: entrada \"dez\"", InputMismatchException.class, () -> {
            Scanner s = new Scanner("dez");
            s.useLocale(Locale.US);
            s.nextDouble();
        });

        esperarExcecao("7 Regra 1: carga horaria = 0", IllegalArgumentException.class,
            () -> new Professor("Joao Souza", "P001", "joao@email.com", "Matematica", 0));

        esperarExcecao("8 Regra 2: turma lotada", TurmaLotadaException.class, () -> {
            Turma turma = new Turma("Turma A", 1);
            turma.matricularAluno(new Aluno("A", "1", "a@email.com", "ADS"));
            turma.matricularAluno(new Aluno("B", "2", "b@email.com", "ADS"));
        });

        esperarExcecao("9 Regra extra: matricula duplicada", IllegalStateException.class, () -> {
            Turma turma = new Turma("Turma B", 5);
            turma.matricularAluno(new Aluno("A", "1", "a@email.com", "ADS"));
            turma.matricularAluno(new Aluno("A2", "1", "a2@email.com", "ADS"));
        });

        esperarExcecao("10 Regra extra: salario = -100", IllegalArgumentException.class,
            () -> new FuncionarioAdministrativo("Ana Costa", "F001", "ana@email.com", "Secretaria", -100));

        esperarExcecao("11 Regra extra: matricula vazia", IllegalArgumentException.class,
            () -> new Aluno("Maria", "   ", "maria@email.com", "ADS"));

        esperarExcecao("12 Caso adicional: nota = NaN", IllegalArgumentException.class,
            () -> aluno.setNota(Double.NaN));

        Aluno a2 = new Aluno("Carlos", "2024002", "carlos@email.com", "ADS");
        a2.setNota(7);
        try {
            a2.setNota(15);
        } catch (IllegalArgumentException e) {
        }
        verificar("13 Estado preservado: nota continua 7.0 apos tentar 15", a2.getNota() == 7.0);

        System.out.println("Resultado: " + passou + " passaram, " + falhou + " falharam.");
    }

    private static void esperarSucesso(String nome, Runnable acao) {
        try {
            acao.run();
            verificar(nome + " -> operacao realizada", true);
        } catch (Exception e) {
            verificar(nome + " -> lancou " + e.getClass().getSimpleName(), false);
        }
    }

    private static void esperarExcecao(String nome, Class<? extends Exception> tipo, Runnable acao) {
        try {
            acao.run();
            verificar(nome + " -> deveria ter sido rejeitado", false);
        } catch (Exception e) {
            verificar(nome + " -> rejeitado com " + e.getClass().getSimpleName(), tipo.isInstance(e));
        }
    }

    private static void verificar(String descricao, boolean ok) {
        if (ok) {
            passou++;
            System.out.println("[PASSOU] " + descricao);
        } else {
            falhou++;
            System.out.println("[FALHOU] " + descricao);
        }
    }
}
