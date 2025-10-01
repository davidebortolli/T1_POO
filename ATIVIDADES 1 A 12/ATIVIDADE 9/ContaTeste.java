public class ContaTeste {
    public static void main(String[] args) {
        ContaPoupanca cp = new ContaPoupanca("100", "Ana", 1000, 5);
        cp.aplicarJuros();
        System.out.println(cp);

        ContaEspecial ce = new ContaEspecial("200", "João", 500, 300);
        ce.sacar(700);
        System.out.println(ce);
    }
}
