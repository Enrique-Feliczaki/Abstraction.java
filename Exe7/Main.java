package Exe7;

public class Main {
    public static void main(String[] args) {
        Quarto quarto = new Quarto(101, "Casal", "Disponível");
        Hospede hospede = new Hospede("Ana Paula", "123.456.789-00");
        Reserva reserva = new Reserva(quarto, hospede, "10/08/2025", "15/08/2025");

        reserva.exibirDados();
    }
}

