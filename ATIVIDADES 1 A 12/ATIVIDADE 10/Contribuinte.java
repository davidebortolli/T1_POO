public abstract class Contribuinte {
    protected String nome;
    protected double rendaAnual;

    public Contribuinte(String nome, double rendaAnual) {
        this.nome = nome;
        this.rendaAnual = rendaAnual;
    }

    public abstract double calcularImposto();

    @Override
    public String toString() {
        return String.format("%s - Renda anual: %.2f | Imposto: %.2f", nome, rendaAnual, calcularImposto());
    }
}
