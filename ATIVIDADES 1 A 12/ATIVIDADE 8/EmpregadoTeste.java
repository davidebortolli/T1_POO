public class EmpregadoTeste {
    public static void main(String[] args) {
        Empregado e = new Empregado("Maria", "Silva", 3000);
        System.out.println(e);
        e.aumentarSalario(10);
        System.out.println("Após aumento: " + e);
    }
}
