public class Produto implements Tributavel {
    private String nome;
    private double preco;

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    @Override
    public double calcularTributo() {
        return preco * 0.1;
    }
}
