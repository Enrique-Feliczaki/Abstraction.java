package Exe4;
public class Main {
    public static void main(String[] args) {
        Departamento depTI = new Departamento("Tecnologia da Informação");

        Funcionario f1 = new Funcionario("Alice", depTI);
        Funcionario f2 = new Funcionario("Bruno", depTI);
        Funcionario f3 = new Funcionario("Carla", depTI);

        depTI.adicionarFuncionario(f1);
        depTI.adicionarFuncionario(f2);
        depTI.adicionarFuncionario(f3);

        depTI.exibirDepartamento();
    }
}
