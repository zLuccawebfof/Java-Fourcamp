import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double saldo = 2000.0;
        List<Double> historico = new ArrayList<>();

        int opcao;

        do {
            System.out.println("\n======= MENU =======");
            System.out.println("1. Atendimento ao cliente");
            System.out.println("2. Fazer transferência");
            System.out.println("3. Listar transferências");
            System.out.println("0. Encerrar");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();

            switch (opcao) {

                case 1:
                    System.out.println("Transferindo para o setor de atendimento ao cliente");
                    break;

                case 2:
                    System.out.print("Qual o valor da sua transação ?\n");
                    double valor = scanner.nextDouble();

                    if(valor < 0){
                        System.out.println("Não pode transferência menor ou igual a 0");
                        break;
                    }

                    if (valor > saldo) {
                        System.out.println("Não pode transferência maior que o saldo");
                    } else {
                        saldo -= valor;
                        historico.add(valor);
                        System.out.println("Transferência realizada com sucesso!");
                        System.out.println("Saldo atualizado: R$ " + saldo);
                    }
                    break;

                case 3:
                    if (historico.isEmpty()) {
                        System.out.println("Nenhuma transferência realizada.");
                    } else {
                        for (int i = 0; i < historico.size(); i++) {
                            System.out.println("Transferência " + (i + 1) + ": R$ " + historico.get(i));
                        }
                    }
                    break;

                case 0:
                    System.out.println("Encerrando programa");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }

        } while (opcao != 0);

        scanner.close();
    }
}
