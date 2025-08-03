package Exe7;

public class Hospede {
    private String nome;
    private String documento;

    public Hospede(String nome, String documento) {
        this.nome = nome;
        this.documento = documento;
    }

    public void exibirDados() {
        System.out.println("Hóspede: " + nome);
        System.out.println("Documento: " + documento);
    }

    public String getNome() {
        return nome;
    }
}

