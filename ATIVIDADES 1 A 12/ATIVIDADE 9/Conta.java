public abstract class Conta {
    protected String numero;
    protected String titular;
    protected double saldo;

    public Conta(String numero, String titular, double saldoInicial) {
        this.numero = numero;
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    public void depositar(double valor) {
        if (valor > 0) saldo += valor;
    }

    public abstract boolean sacar(double valor);

    @Override
    public String toString() {
        return String.format("Conta %s | Titular: %s | Saldo: %.2f", numero, titular, saldo);
    }
}
