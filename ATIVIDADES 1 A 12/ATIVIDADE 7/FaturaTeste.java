public class FaturaTeste {
    public static void main(String[] args) {
        Fatura f = new Fatura("001", "Teclado Mecânico", 2, 150.0);
        System.out.println(f);
        Fatura f2 = new Fatura("002", "Mouse Gamer", -3, -50.0);
        System.out.println(f2);
    }
}
