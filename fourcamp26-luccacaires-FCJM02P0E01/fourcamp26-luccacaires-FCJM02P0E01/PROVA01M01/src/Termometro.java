import java.util.Locale;
import java.util.Scanner;

public class Termometro {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Informe a origem (C, F ou K): ");
        String origem = sc.next().toUpperCase();

        System.out.print("Informe para qual você quer converter (C, F ou K): ");
        String destino = sc.next().toUpperCase();


        if (!unidadeValida(origem) || !unidadeValida(destino)) {
            System.out.println("Erro! Apenas C, F ou K.");
            return;
        }


        if (origem.equals(destino)) {
            System.out.println("Erro! Não é permitido converter pra mesma unidade.");
            return;
        }

        System.out.print("Informe o valor da temperatura: ");
        double valor = sc.nextDouble();


        if (!temperaturaValida(origem, valor)) {
            System.out.println("Erro! temperatura abaixo 0 ");
            return;
        }

        double resultado = converter(origem, destino, valor);


        if (destino.equals("K")) {
            System.out.printf("Resultado: %.4f K%n", resultado);
        } else { // Conversão de C e F
            System.out.printf("Resultado: %.2f %s%n", resultado, destino);
        }

        sc.close();
    }


    public static boolean unidadeValida(String u) {
        return u.equals("C") || u.equals("F") || u.equals("K");
    }

    public static boolean temperaturaValida(String unidade, double valor) {
        switch (unidade) {
            case "C":
                return valor >= -273.15;
            case "F":
                return valor >= -459.67;
            case "K":
                return valor > 0;
            default:
                return false;
        }
    }


    public static double converter(String origem, String destino, double v) {


        double celsius;
        switch (origem) {
            case "C":
                celsius = v;
                break;
            case "F":
                celsius = (v - 32) * 5 / 9;
                break;
            case "K":
                celsius = v - 273.15;
                break;
            default:
                throw new IllegalArgumentException();
        }


        switch (destino) {
            case "C":
                return celsius;
            case "F":
                return (celsius * 9 / 5) + 32;
            case "K":
                return celsius + 273.15;
            default:
                throw new IllegalArgumentException();
        }
    }
}