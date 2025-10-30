public class Programador extends Funcionario {
    String linguagemPrincipal;
    int projetosConcluidos;

    public Programador (String n, String c, double s, String lp, int p) {
        super(n, c, s);
        this.linguagemPrincipal = lp;
        this.projetosConcluidos = p;
    }

    @Override
    public double calcularBonificacao() {
        double bonus = this.getSalarioBase() * 1.1;
        double valor = this.projetosConcluidos * 500;
        return bonus + valor;
    }
}
