public class Funcionario {
    String nome;
    String cpf;
    double salarioBase;

    public Funcionario (String n, String c, double s) {
        this.nome = n;
        this.cpf = c;
        this.salarioBase = s;
    }

    public double getSalarioBase() {
        return this.salarioBase;
    }

    public void visualizarDados() {
        System.out.println("Nome: " + this.nome + "\nCPF: " + this.cpf + "\nSalário: "  + this.salarioBase);
    }

    public double calcularBonificacao() {
        return 0.0;
    }
}
