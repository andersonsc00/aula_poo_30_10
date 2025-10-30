import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Gerente g1 = new Gerente("Marcos", "12345678", 5000.00, 3);
        Gerente g2 = new Gerente("Beatriz", "225544678", 5000.00, 2);
        Programador p1 = new Programador("Laura", "78945612312", 4000.00, "Java", 2);
        Programador p2 = new Programador("Pedro", "72224612312", 4000.00, "Python", 1);
        Programador p3 = new Programador("Vitor", "11145612312", 4000.00, "Java", 3);

        ArrayList<Funcionario> func = new ArrayList<>();
        func.add(g1);
        func.add(g2);
        func.add(p1);
        func.add(p2);
        func.add(p3);

        FolhaDePagamento fp = new FolhaDePagamento();
        fp.gerarFolhaDePagamento(func);

        /* ArrayList<Gerente> gerentes = new ArrayList<>();
        gerentes.add(g1);
        gerentes.add(g2);

        for (Gerente g: gerentes) {
            double bonus = g.calcularBonificacao();
            g.visualizarDados();
            System.out.println("Bônus: " + bonus +"\n");
        } */

    }
}