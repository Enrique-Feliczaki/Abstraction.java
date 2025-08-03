package Exe7;

public class Reserva {
    private Quarto quarto;
    private Hospede hospede;
    private String dataEntrada;
    private String dataSaida;

    public Reserva(Quarto quarto, Hospede hospede, String dataEntrada, String dataSaida) {
        this.quarto = quarto;
        this.hospede = hospede;
        this.dataEntrada = dataEntrada;
        this.dataSaida = dataSaida;
    }

    public void exibirDados() {
        System.out.println("=== Dados da Reserva ===");
        hospede.exibirDados();
        quarto.exibirDados();
        System.out.println("Data de entrada: " + dataEntrada);
        System.out.println("Data de saída: " + dataSaida);
    }
}

