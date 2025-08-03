package Exe2;
// Crie a classe Aluno com os atributos nome, 
// matrícula e um vetor de notas. Implemente os métodos adicionarNota(float nota), 
// calcularMedia() e exibirBoletim().

import java.util.ArrayList;

public class Aluno {
    String nome;
    String matricula;
    ArrayList<Float> notas;

    public Aluno(String nome, String matricula){
        this.nome = nome;
        this.matricula = matricula;
        this.notas = new ArrayList<>();
    }

    public void adicionarNota(float nota){
        notas.add(nota);
    }

    public float calcularMedia() {
        if (notas.isEmpty()) {
            return 0;
        }

        float soma = 0;
        for (float nota : notas) {
            soma += nota;
        }
        return soma / notas.size();
    }

    public void exibirBoletim() {
        System.out.println("Nome: " + nome);
        System.out.println("Matrícula: " + matricula);
        System.out.print("Notas: ");
        for (float nota : notas) {
            System.out.print(nota + " ");
        }
        System.out.println("\nMédia: " + calcularMedia());
    }

    public static void main(String[] args) {
        Aluno aluno1 = new Aluno("Maria Silva", "202512345");
        aluno1.adicionarNota(8.5f);
        aluno1.adicionarNota(7.0f);
        aluno1.adicionarNota(9.2f);

        aluno1.exibirBoletim();
    }
}
