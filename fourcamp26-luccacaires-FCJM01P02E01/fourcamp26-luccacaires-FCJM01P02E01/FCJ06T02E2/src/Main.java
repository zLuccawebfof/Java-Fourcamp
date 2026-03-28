import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Agencia agencia = new Agencia(1);

        Conta contaOrigem = new Conta(1, 1000f, agencia);
        Conta contaDestino = new Conta(2, 500f, agencia);

        int opcao;

        do {

            System.out.println("Deseja fazer uma transferência?");
            System.out.println("1 – Sim");
            System.out.println("2 – Não");

            opcao = sc.nextInt();

            if (opcao == 1) {

                float valor = sc.nextFloat();

                contaOrigem.fazerTransferencia(contaDestino, valor);
            }

        } while (opcao == 1);

        sc.close();
    }
}