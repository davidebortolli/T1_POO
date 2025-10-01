public class Carro {
    private String modelo;
    private boolean ligado;
    private double velocidade;

    public Carro(String modelo) {
        this.modelo = modelo;
        this.ligado = false;
        this.velocidade = 0;
    }

    public String getModelo() { return modelo; }

    public void ligar() {
        if (!ligado) {
            ligado = true;
            System.out.println("Carro ligado.");
        }
    }

    public void desligar() {
        if (ligado && velocidade == 0) {
            ligado = false;
            System.out.println("Carro desligado.");
        } else if (velocidade > 0) {
            System.out.println("Não é possível desligar em movimento.");
        }
    }

    public void acelerar(double incremento) {
        if (!ligado) {
            System.out.println("Ligue o carro primeiro.");
            return;
        }
        velocidade += incremento;
        System.out.println("Acelerando. Velocidade atual: " + velocidade + " km/h");
    }

    public void frear(double decrescimo) {
        velocidade = Math.max(0, velocidade - decrescimo);
        System.out.println("Freando. Velocidade atual: " + velocidade + " km/h");
    }
}
