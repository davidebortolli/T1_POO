public class Servico implements Tributavel {
    private String descricao;
    private double valor;

    public Servico(String descricao, double valor) {
        this.descricao = descricao;
        this.valor = valor;
    }

    @Override
    public double calcularTributo() {
        return valor * 0.15;
    }
}
