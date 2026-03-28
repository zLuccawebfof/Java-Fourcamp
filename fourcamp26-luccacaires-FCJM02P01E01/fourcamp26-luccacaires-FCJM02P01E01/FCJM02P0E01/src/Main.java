import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Radar radar = new Radar();
        Veiculo veiculo = new Veiculo();

        int opcao;

        radar.setVelocidadeMaxima(50);

        do {

            System.out.println("======Menu======");
            System.out.println("1. Alterar velocidade máxima do rada");
            System.out.println("2. Analisar possível infração");
            System.out.println("3. Listar infrações");
            System.out.println("0 - Encerrar");

            opcao = sc.nextInt();

            switch (opcao) {

                case 1:
                    System.out.println("Qual a sua velocidade máxima ?");
                    radar.setVelocidadeMaxima(sc.nextInt());
                    System.out.println("Sua velocidade máxima foi alterada com sucesso");

                    break;

                case 2:
                    sc.nextLine();

                    System.out.println("Digite a do carro placa:");
                    veiculo.setPlaca(sc.nextLine());

                    System.out.println("Digite a velocidade:");
                    veiculo.setVelocidade(sc.nextInt());

                    System.out.println("O se é elétrico? (true/false)");
                    veiculo.setEletrico(sc.nextBoolean());

                    radar.analisar(veiculo);

                    break;

                case 3:
                    radar.listarInfracoes();

                    break;

                case 0:
                    System.out.println("Encerrar Programa.");

                    break;

                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }
}