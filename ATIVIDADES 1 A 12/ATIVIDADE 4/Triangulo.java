public class Triangulo {
    private double a, b, c;

    public Triangulo(double a, double b, double c) {
        this.a = a; this.b = b; this.c = c;
    }

    public boolean ehValido() {
        return (a + b > c) && (a + c > b) && (b + c > a);
    }

    public double perimetro() {
        if (!ehValido()) throw new IllegalStateException("Triângulo inválido");
        return a + b + c;
    }

    public double area() {
        if (!ehValido()) throw new IllegalStateException("Triângulo inválido");
        double s = perimetro() / 2.0;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }

    @Override
    public String toString() {
        return String.format("Triângulo{a=%.2f, b=%.2f, c=%.2f, valido=%b}", a, b, c, ehValido());
    }
}
