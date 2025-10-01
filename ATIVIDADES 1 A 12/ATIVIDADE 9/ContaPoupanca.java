public class ContaPoupanca extends Conta {
    private double taxaJuros;

    public ContaPoupanca(String numero, String titular, double saldoInicial, double taxaJuros) {
        super(numero, titular, saldoInicial);
        this.taxaJuros = taxaJuros;
    }

    @Override
    public boolean sacar(double valor) {
        if (valor > 0 && valor <= saldo) {
            saldo -= valor;
            return true;
        }
        return false;
    }

    public void aplicarJuros() {
        saldo += saldo * (taxaJuros / 100);
    }
}
