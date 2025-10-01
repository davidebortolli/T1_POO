public class Circulo {
    private double raio;

    public Circulo(double raio) {
        setRaio(raio);
    }

    public double getRaio() { return raio; }
    public void setRaio(double raio) {
        if (raio < 0) throw new IllegalArgumentException("Raio não pode ser negativo");
        this.raio = raio;
    }

    public double area() {
        return Math.PI * raio * raio;
    }

    public double perimetro() {
        return 2 * Math.PI * raio;
    }

    @Override
    public String toString() {
        return String.format("Círculo{raio=%.2f, area=%.4f, perimetro=%.4f}", raio, area(), perimetro());
    }
}
