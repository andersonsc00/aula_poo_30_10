public class Gerente extends Funcionario {
    String senha;
    int numFuncGerenciados;

    public Gerente (String n, String c, double s, int qtde) {
        super(n, c, s);
        this.numFuncGerenciados = qtde;
    }

    @Override
    public double calcularBonificacao () {
        double bonus = this.getSalarioBase() * 1.15;
        return bonus + 1000;
    }
}
