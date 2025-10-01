public class Empregado {
    private String nome;
    private String sobrenome;
    private double salarioMensal;

    public Empregado(String nome, String sobrenome, double salarioMensal) {
        this.nome = nome;
        this.sobrenome = sobrenome;
        setSalarioMensal(salarioMensal);
    }

    public void setSalarioMensal(double salarioMensal) {
        this.salarioMensal = salarioMensal < 0 ? 0 : salarioMensal;
    }

    public double getSalarioAnual() {
        return salarioMensal * 12;
    }

    public void aumentarSalario(double percentual) {
        if (percentual > 0) {
            salarioMensal += salarioMensal * (percentual / 100.0);
        }
    }

    @Override
    public String toString() {
        return String.format("%s %s - Salário mensal: %.2f | Anual: %.2f",
                nome, sobrenome, salarioMensal, getSalarioAnual());
    }
}
