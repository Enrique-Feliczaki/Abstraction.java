package Exe7;

public class Quarto {
    private int numero;
    private String tipo;
    private String status;

    public Quarto(int numero, String tipo, String status) {
        this.numero = numero;
        this.tipo = tipo;
        this.status = status;
    }

    public void exibirDados() {
        System.out.println("Quarto nº: " + numero);
        System.out.println("Tipo: " + tipo);
        System.out.println("Status: " + status);
    }

    public int getNumero() {
        return numero;
    }
}
