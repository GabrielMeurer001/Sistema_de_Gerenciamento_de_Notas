package br.com.gabriel.grades.model;

/**
 * Classe que representa um Aluno.
 * Contém o nome e um array unidimensional de notas.
 */
public class Aluno {

    private String nome;
    private double[] notas; // Notas dos 4 bimestres

    public Aluno(String nome) {
        this.nome = nome;
        this.notas = new double[4]; // Inicializa com 4 posições
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double[] getNotas() {
        return notas;
    }

    public void setNota(int bimestre, double nota) {
        if (bimestre >= 1 && bimestre <= 4) {
            this.notas[bimestre - 1] = nota;
        } else {
            System.err.println("Bimestre inválido!");
        }
    }
}
