import java.util.ArrayList;
import java.util.List;

public class Calculadora {
    private final List<Double> numeros = new ArrayList<>();

    public void adicionar(double valor) {
        numeros.add(valor);
    }

    public void limpar() {
        numeros.clear();
    }

    public List<Double> getNumeros() {
        return new ArrayList<>(numeros);
    }

    public double soma() {
        double s = 0;
        for (double d : numeros) s += d;
        return s;
    }

    public double subtracao() {
        if (numeros.isEmpty()) return 0;
        double r = numeros.get(0);
        for (int i = 1; i < numeros.size(); i++) r -= numeros.get(i);
        return r;
    }

    public double multiplicacao() {
        if (numeros.isEmpty()) return 0;
        double r = 1;
        for (double d : numeros) r *= d;
        return r;
    }

    public double divisao() {
        if (numeros.isEmpty()) return 0;
        double r = numeros.get(0);
        for (int i = 1; i < numeros.size(); i++) {
            double d = numeros.get(i);
            if (d == 0) throw new ArithmeticException("Divisão por zero");
            r /= d;
        }
        return r;
    }
}
