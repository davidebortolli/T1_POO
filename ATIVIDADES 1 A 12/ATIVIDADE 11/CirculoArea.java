public class CirculoArea implements AreaCalculavel {
    private double raio;

    public CirculoArea(double raio) {
        this.raio = raio;
    }

    @Override
    public double calcularArea() {
        return Math.PI * raio * raio;
    }
}
