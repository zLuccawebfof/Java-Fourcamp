import java.util.Scanner;

public class Transacoes {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String saldoStr = sc.nextLine().replace(",", ".");
        double saldo = Double.parseDouble(saldoStr);

        int operacao = Integer.parseInt(sc.nextLine());

        if (operacao < 0){
            System.out.println("Opção inválida!");
            return;
        }

        if (operacao == 1) {
            System.out.printf("Saldo atual: R$ %.2f%n", saldo);

        } else if (operacao == 2) {
            String saqueStr = sc.nextLine().replace(",", ".");
            double saque = Double.parseDouble(saqueStr);

            boolean maisDeDuasCasas = (saque * 100) % 1 != 0;

            if (saque < 1.00 || maisDeDuasCasas) {
                System.out.println("Valor inválido para saque");
            } else if (saque > saldo){
                System.out.printf("Valor do saque maior do que o saldo disponível: R$%.2f%n", saldo);
            } else {
                saldo -= saque;
                System.out.printf("Saldo atual: R$ %.2f%n", saldo);
            }

        } else if (operacao == 3) {
            System.out.println("Encerrando a operação");

        } else {
            System.out.println("Opção inválida!");
        }

        sc.close();
    }
}



