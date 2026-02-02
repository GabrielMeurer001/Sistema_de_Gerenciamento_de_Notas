package br.com.gabriel.grades.service;

import br.com.gabriel.grades.model.Aluno;

/**
 * Calculadora: lógica matemática e algoritmos.
 * Contém métodos estáticos .
 */
public class CalculadoraAcademica {

    /**
     * Calcula a média aritmética simples de um array de notas.
     * 
     * notas Array de double.
     * Média calculada.
     */
    public static double calcularMedia(double[] notas) {
        if (notas == null || notas.length == 0)
            return 0.0;

        double soma = 0.0;
        for (double nota : notas) {
            soma += nota;
        }
        return soma / notas.length;
    }

    /**
     * Algoritmo BUBBLE SORT Manual.
     * Ordena o array de alunos com base na média Decrescente.
     */
    public static void ordenarPorMediaDecrescente(Aluno[] alunos) {
        if (alunos == null || alunos.length <= 1)
            return;

        int n = alunos.length;
        // Laço externo do Bubble Sort
        for (int i = 0; i < n - 1; i++) {
            // Laço interno para comparações adjacentes
            for (int j = 0; j < n - i - 1; j++) {

                double mediaAtual = calcularMedia(alunos[j].getNotas());
                double mediaProximo = calcularMedia(alunos[j + 1].getNotas());

                // Se a média atual for MENOR que a do próximo, troca
                if (mediaAtual < mediaProximo) {
                    Aluno temp = alunos[j];
                    alunos[j] = alunos[j + 1];
                    alunos[j + 1] = temp;
                }
            }
        }
    }

    /**
     * Identifica a MAIOR nota de toda a turma.
     */
    public static double encontrarMaiorNotaTurma(Aluno[] alunos) {
        double maior = Double.MIN_VALUE;
        for (Aluno a : alunos) {
            if (a != null) {
                for (double nota : a.getNotas()) {
                    if (nota > maior)
                        maior = nota;
                }
            }
        }
        return maior;
    }

    /**
     * Identifica a MENOR nota de toda a turma.
     */
    public static double encontrarMenorNotaTurma(Aluno[] alunos) {
        double menor = Double.MAX_VALUE;
        for (Aluno a : alunos) {
            if (a != null) {
                for (double nota : a.getNotas()) {
                    if (nota < menor)
                        menor = nota;
                }
            }
        }
        return menor;
    }
}
