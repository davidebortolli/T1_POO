public class PessoaFisica extends Contribuinte {
    private int dependentes;

    public PessoaFisica(String nome, double rendaAnual, int dependentes) {
        super(nome, rendaAnual);
        this.dependentes = dependentes;
    }

    @Override
    public double calcularImposto() {
        double base = rendaAnual - dependentes * 2000;
        return base > 0 ? base * 0.15 : 0;
    }
}
