import java.util.Scanner;

public class DiaDaSemana1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Digite um dia da semana:");
        String entrada = sc.nextLine();

        try {
            DiaDaSemana dia = DiaDaSemana.valueOf(
                    entrada.substring(0,1).toUpperCase() +
                            entrada.substring(1).toLowerCase()
            );

            System.out.println(dia.getDisplay());

        } catch (IllegalArgumentException e) {
            System.out.println("Tente novamente!");
        }
    }
}
