package Exe3;
import java.util.ArrayList;

public class Pedido {
    private Cliente cliente;
    private ArrayList<Prato> pratos;

    public Pedido(Cliente cliente) {
        this.cliente = cliente;
        this.pratos = new ArrayList<>();
    }

    public void adicionarPrato(Prato prato) {
        pratos.add(prato);
    }

    public void exibirPedido() {
        cliente.exibirNome();
        System.out.println("Pratos do pedido:");
        double total = 0;
        for (Prato prato : pratos) {
            prato.exibirPrato();
            total += prato.getPreco();
        }
        System.out.println("Total do pedido: R$" + total);
    }
}
