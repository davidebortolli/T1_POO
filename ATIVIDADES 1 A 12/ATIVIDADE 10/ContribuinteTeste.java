public class ContribuinteTeste {
    public static void main(String[] args) {
        Contribuinte pf = new PessoaFisica("Carlos", 50000, 2);
        Contribuinte pj = new PessoaJuridica("Tech Ltda", 200000, 15);
        System.out.println(pf);
        System.out.println(pj);
    }
}
