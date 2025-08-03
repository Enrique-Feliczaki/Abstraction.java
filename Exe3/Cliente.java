package Exe3;
public class Cliente {
    private String nome;

    public Cliente(String nome) {
        this.nome = nome;
    }

    public void exibirNome() {
        System.out.println("Cliente: " + nome);
    }

    public String getNome() {
        return nome;
    }
}

