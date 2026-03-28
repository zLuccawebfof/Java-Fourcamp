public class Main {
    public static void main(String[] args) {

        Desenvolvedor dev = new Desenvolvedor("Lucca", 3000);

        System.out.println("Nome: " + dev.getNome());
        System.out.println("Salário final: " + dev.calcularSalarioFinal());
    }
}