import java.util.Scanner;

public class OperacaoAritmetica1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o primeiro número:");
        double a = sc.nextDouble();

        System.out.println("Digite o segundo número:");
        double b = sc.nextDouble();

        System.out.println("Escolha a operação:");
        System.out.println("1.Soma");
        System.out.println("2.Subtração");
        System.out.println("3.Multiplicação");
        System.out.println("4.Divisão");
        System.out.println("5.Resto");

        int opcao = sc.nextInt();

        if (opcao < 1 || opcao > 5) {
            System.out.println("Opção inválida!");
            return;
        }

        OperacaoAritmetica operacao = OperacaoAritmetica.values()[opcao - 1];

        double resultado = operacao.calcular(a, b);

        System.out.println("Resultado: " + resultado);
    }
}
