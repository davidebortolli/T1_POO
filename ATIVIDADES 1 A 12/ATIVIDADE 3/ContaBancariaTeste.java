public class ContaBancariaTeste {
    public static void main(String[] args) {
        ContaBancaria c = new ContaBancaria("12345-6", "Davi", 500.0);
        System.out.println(c);
        c.depositar(250);
        System.out.println("Após depósito: " + c);
        boolean ok = c.sacar(1000);
        System.out.println("Tentativa saque 1000: " + (ok ? "sucesso" : "falha"));
        ok = c.sacar(200);
        System.out.println("Tentativa saque 200: " + (ok ? "sucesso" : "falha"));
        System.out.println("Saldo final: " + c.getSaldo());
    }
}
