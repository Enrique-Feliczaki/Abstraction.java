package Exe4;
public class Funcionario {
    private String nome;
    private Departamento departamento;

    public Funcionario(String nome, Departamento departamento) {
        this.nome = nome;
        this.departamento = departamento;
    }

    public String getNome() {
        return nome;
    }

    public Departamento getDepartamento() {
        return departamento;
    }

    public void exibirFuncionario() {
        System.out.println("Funcionário: " + nome + " | Departamento: " + departamento.getNome());
    }
}
