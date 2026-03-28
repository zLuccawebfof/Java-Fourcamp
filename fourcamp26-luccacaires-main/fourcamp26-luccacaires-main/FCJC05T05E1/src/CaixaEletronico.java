import java.util.Locale;
import java.util.Scanner;

public class CaixaEletronico {

    public static void main(String[] args) {

        Locale.setDefault(new Locale("pt", "BR"));
        Scanner sc = new Scanner(System.in);

        double saldo = 200.00;

        while (true) {

            int operacao = sc.nextInt();


            if (operacao == 0) {
                break;
            }


            if (operacao == 1) {
                System.out.printf("Saldo atual: R$ %.2f%n", saldo);
            }


            else if (operacao == 2) {
                double deposito = sc.nextDouble();


                if (deposito % 1 != 0) {
                    System.out.println("Não é possível depositar centavos");
                }

                else if (deposito <= 1) {
                    System.out.println("Valor inválido");
                }
                else {
                    saldo += deposito;
                    System.out.printf("Valor de R$ %.2f depositado. ", deposito);
                    System.out.printf("Saldo atual: R$ %.2f%n", saldo);
                }
            }


            else if (operacao == 3) {
                double saque = sc.nextDouble();


                if (saque % 1 != 0) {
                    System.out.println("Não é possível sacar centavos");
                }

                else if (saque <= 1) {
                    System.out.println("Valor inválido");
                }

                else if (saque > saldo) {
                    System.out.println("Saldo insuficiente");
                }
                else {
                    saldo -= saque;
                    System.out.printf("Valor de R$ %.2f sacado. ", saque);
                    System.out.printf("Saldo atual: R$ %.2f%n", saldo);
                }
            }

            else {
                System.out.println("Opção inválida");
            }
        }

        sc.close();
    }
}
