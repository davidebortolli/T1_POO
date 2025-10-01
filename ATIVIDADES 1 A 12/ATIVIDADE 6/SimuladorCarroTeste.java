public class SimuladorCarroTeste {
    public static void main(String[] args) {
        Motorista m = new Motorista("Davi", "BR123456");
        Carro carro = new Carro("Fiat Uno");
        m.dirigir(carro);
        carro.frear(10);
        carro.frear(25);
        carro.desligar();
        carro.frear(5);
        carro.desligar();
    }
}
