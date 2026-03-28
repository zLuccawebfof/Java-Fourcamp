import java.util.Scanner;
import java.util.Locale;

public class Media {
    public static void main(String[] args) {

        Locale brasil = new Locale("pt", "BR");
        Scanner sc = new Scanner(System.in);
        sc.useLocale(brasil);

        double soma = 0.0;
        int quantidade = 0;

        while (true) {
            double nota = sc.nextDouble();

            if (nota < 0) {
                break;
            }

            if (nota > 10) {
                System.out.println("Nota inválida");
                return;
            }

            soma += nota;
            quantidade++;
        }

        if (quantidade == 0) {
            System.out.println("Nenhuma nota foi informada");
        } else {
            double media = soma / quantidade;
            System.out.printf(brasil, "A média final do aluno é: %.2f\n", media);
        }

        sc.close();
    }
}
