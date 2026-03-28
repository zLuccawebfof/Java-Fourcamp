import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Digite a quantidade de vagas do estacionamento:");
        int vagas = sc.nextInt();
        sc.nextLine();

        Estacionamento estacionamento = new Estacionamento(vagas);

        int opcao;

        do {
            System.out.println("1 - Registrar entrada de veículo");
            System.out.println("2 - Registrar saída de veículo");
            System.out.println("3 - Listar veículos estacionados");
            System.out.println("4 - Mostrar total de veículos que já usaram");
            System.out.println("0 - Encerrar");

            opcao = sc.nextInt();
            sc.nextLine();
            switch (opcao) {

                case 1:
                    System.out.println("Placa:");
                    String placa = sc.nextLine();
                    System.out.println("Modelo:");
                    String modelo = sc.nextLine();
                    estacionamento.registrarEntrada(placa, modelo);
                    break;

                case 2:
                    System.out.println("Placa:");
                    String placaSaida = sc.nextLine();
                    estacionamento.registrarSaida(placaSaida);
                    break;

                case 3:
                    estacionamento.listarVeiculos();
                    break;

                case 4:
                    System.out.println("Total de veículos que já entraram: "
                            + Estacionamento.getTotalVeiculosEntraram());
                    break;

                case 0:
                    System.out.println("Sistema encerrado.");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }
}

