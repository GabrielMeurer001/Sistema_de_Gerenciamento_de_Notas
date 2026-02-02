package br.com.gabriel.grades;

import br.com.gabriel.grades.model.Aluno;
import br.com.gabriel.grades.service.CalculadoraAcademica;
import java.util.Scanner;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);
        Aluno[] alunos = null;
        boolean executando = true;

        System.out.println("=== SISTEMA ACADÊMICO: MATRIZES E ALGORITMOS ===");

        while (executando) {
            exibirMenu();
            int opcao = lerInteiro(scanner);

            switch (opcao) {
                case 1:
                    alunos = inicializarTurma(scanner);
                    break;
                case 2:
                    if (alunos != null) {
                        lancarNotas(scanner, alunos);
                    } else {
                        System.out.println("\n[ERRO] A turma ainda não foi inicializada (Opção 1)!");
                    }
                    break;
                case 3:
                    if (alunos != null && verificarNotasLancadas(alunos)) {
                        exibirRelatorioFinal(alunos);
                    } else {
                        System.out.println("\n[ERRO] Turma vazia ou notas não lançadas totalmente.");
                    }
                    break;
                case 0:
                    executando = false;
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção Inválida!");
            }
        }
        scanner.close();
    }

    private static void exibirMenu() {
        System.out.println("\n--- MENU ---");
        System.out.println("1. Inicializar Turma e Alunos");
        System.out.println("2. Lançar Notas (Preencher Matriz)");
        System.out.println("3. Exibir Ranking e Estatísticas (Bubble Sort)");
        System.out.println("0. Sair");
        System.out.print("Escolha: ");
    }

    private static Aluno[] inicializarTurma(Scanner sc) {
        System.out.print("\nQuantos alunos tem na turma? ");
        int n = lerInteiro(sc);

        Aluno[] novaTurma = new Aluno[n];

        // Limpar buffer antes de ler strings
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.print("Nome do Aluno " + (i + 1) + ": ");
            String nome = sc.nextLine();
            novaTurma[i] = new Aluno(nome);
        }
        System.out.println("Turma de " + n + " alunos criada com sucesso!");
        return novaTurma;
    }

    private static void lancarNotas(Scanner sc, Aluno[] alunos) {
        System.out.println("\n--- LANÇAMENTO DE NOTAS ---");

        for (int i = 0; i < alunos.length; i++) {
            Aluno aluno = alunos[i];
            System.out.println("Aluno: " + aluno.getNome());

            for (int j = 0; j < 4; j++) {
                System.out.print("  Nota Bimestre " + (j + 1) + ": ");
                double nota = lerDouble(sc);
                aluno.setNota(j + 1, nota);
            }
        }
        System.out.println("Notas registradas!");
    }

    private static void exibirRelatorioFinal(Aluno[] alunos) {
        // Ordenar (Processamento)
        CalculadoraAcademica.ordenarPorMediaDecrescente(alunos);

        // Calcular Estatísticas Globais
        double maiorTurma = CalculadoraAcademica.encontrarMaiorNotaTurma(alunos);
        double menorTurma = CalculadoraAcademica.encontrarMenorNotaTurma(alunos);

        // Exibir Tabela
        System.out.println("\n------------------------RELATÓRIO FINAL------------------------");
        // Cabeçalho
        // %-20s = String alinhada à esquerda com 20 espaços
        // %10s = String alinhada à direita com 10 espaços
        System.out.printf("%-20s | %8s | %8s | %8s | %8s | %10s%n",
                "NOME", "B1", "B2", "B3", "B4", "MÉDIA");
        System.out.println("---------------------------------------------------------------------------------");

        for (Aluno a : alunos) {
            double[] n = a.getNotas();
            double media = CalculadoraAcademica.calcularMedia(n);

            System.out.printf("%-20s | %8.1f | %8.1f | %8.1f | %8.1f | %10.2f%n",
                    a.getNome(), n[0], n[1], n[2], n[3], media);
        }
        System.out.println("------------------------ESTATÍSTICAS DA TURMA------------------------");
        System.out.println("Maior Nota Individual: " + maiorTurma);
        System.out.println("Menor Nota Individual: " + menorTurma);
    }

    // Utilitário para ler inteiro sem quebrar o programa
    private static int lerInteiro(Scanner sc) {
        try {
            return sc.nextInt();
        } catch (Exception e) {
            sc.nextLine(); // limpar lixo do buffer
            return -1;
        }
    }

    // Utilitário para ler double
    private static double lerDouble(Scanner sc) {
        try {
            return sc.nextDouble();
        } catch (Exception e) {
            sc.nextLine();
            return 0.0;
        }
    }

    private static boolean verificarNotasLancadas(Aluno[] alunos) {
        return true;
    }
}
