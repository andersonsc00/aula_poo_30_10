import java.util.ArrayList;

public class FolhaDePagamento {

    public void gerarFolhaDePagamento(ArrayList<Funcionario> func) {
        System.out.println("***** Folha de Pagamento *****");
        for(Funcionario f: func) {
            double bonus = f.calcularBonificacao();
            f.visualizarDados();
            System.out.println("Salário Final " + "(Salario base + Bonus): " + bonus);
            System.out.println("------------------");
        }
    }
}
