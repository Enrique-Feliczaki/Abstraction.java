package Exe4;
import java.util.ArrayList;

public class Departamento {
    private String nome;
    private ArrayList<Funcionario> funcionarios;

    public Departamento(String nome) {
        this.nome = nome;
        this.funcionarios = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public void adicionarFuncionario(Funcionario funcionario) {
        funcionarios.add(funcionario);
    }

    public void exibirDepartamento() {
        System.out.println("Departamento: " + nome);
        System.out.println("Funcionários:");
        for (Funcionario f : funcionarios) {
            System.out.println("- " + f.getNome());
        }
    }
}
