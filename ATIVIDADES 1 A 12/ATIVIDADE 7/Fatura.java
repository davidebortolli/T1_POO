public class Fatura {
    private String numero;
    private String descricao;
    private int quantidade;
    private double precoUnitario;

    public Fatura(String numero, String descricao, int quantidade, double precoUnitario) {
        this.numero = numero;
        this.descricao = descricao;
        setQuantidade(quantidade);
        setPrecoUnitario(precoUnitario);
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade < 0 ? 0 : quantidade;
    }

    public void setPrecoUnitario(double precoUnitario) {
        this.precoUnitario = precoUnitario < 0 ? 0 : precoUnitario;
    }

    public double getValorFatura() {
        return quantidade * precoUnitario;
    }

    @Override
    public String toString() {
        return String.format("Fatura #%s - %s | Qtd: %d | Preço: %.2f | Total: %.2f",
                numero, descricao, quantidade, precoUnitario, getValorFatura());
    }
}
