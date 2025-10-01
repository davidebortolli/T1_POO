public class TributavelTeste {
    public static void main(String[] args) {
        Tributavel p = new Produto("Notebook", 3000);
        Tributavel s = new Servico("Consultoria", 2000);
        System.out.println("Imposto produto: " + p.calcularTributo());
        System.out.println("Imposto serviço: " + s.calcularTributo());
    }
}
