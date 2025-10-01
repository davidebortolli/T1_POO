public class CalculadoraTeste {
    public static void main(String[] args) {
        Calculadora calc = new Calculadora();
        calc.adicionar(12);
        calc.adicionar(3);
        calc.adicionar(2);

        System.out.println("Números: " + calc.getNumeros());
        System.out.println("Soma: " + calc.soma());
        System.out.println("Subtração: " + calc.subtracao());
        System.out.println("Multiplicação: " + calc.multiplicacao());
        System.out.println("Divisão: " + calc.divisao());
    }
}
