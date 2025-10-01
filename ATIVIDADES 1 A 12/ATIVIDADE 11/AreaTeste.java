public class AreaTeste {
    public static void main(String[] args) {
        AreaCalculavel r = new Retangulo(5, 3);
        AreaCalculavel c = new CirculoArea(2);
        System.out.println("Área do retângulo: " + r.calcularArea());
        System.out.println("Área do círculo: " + c.calcularArea());
    }
}
