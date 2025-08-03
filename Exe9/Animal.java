package Exe9;

public class Animal {
    private String nome;
    private String especie;
    private int idade;

    public Animal(String nome, String especie, int idade) {
        this.nome = nome;
        this.especie = especie;
        this.idade = idade;
    }

    public void fazerBarulho() {
        System.out.println(nome + " faz um barulho!");
    }

    public static void main(String[] args) {
        Animal cachorro = new Animal("Rex", "Cachorro", 5);
        Animal gato = new Animal("Mimi", "Gato", 3);

        cachorro.fazerBarulho();
        gato.fazerBarulho();
    }
}

