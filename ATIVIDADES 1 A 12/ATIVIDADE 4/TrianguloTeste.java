public class TrianguloTeste {
    public static void main(String[] args) {
        Triangulo t = new Triangulo(3, 4, 5);
        System.out.println(t);
        if (t.ehValido()) {
            System.out.printf("Área: %.4f Perímetro: %.2f%n", t.area(), t.perimetro());
        }
    }
}
