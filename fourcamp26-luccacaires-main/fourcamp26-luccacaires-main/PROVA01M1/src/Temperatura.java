import java.util.Locale;
import java.util.Scanner;

public class Temperatura {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Informe a origem (C, F ou K): ");
        String origem = sc.next();

        System.out.print("Informe para qual você quer converter (C, F ou K): ");
        String destino = sc.next();

        //validação
        if(!unidade(origem) || !unidade(destino)){
            System.out.println("Apenas temperaturas C,F, ou K");
            return;
        }

        if(origem.equals(destino)) {
            System.out.println("Não é permitido converter a mesma temperatura");
            return;
        }

        System.out.println("Informe a temperatura: ");
        double valor = sc.nextDouble();

        if(!temperatura(origem, valor)){
            System.out.println("Erro, temperatura abaixo de 0");
            return;
        }

        double resultado = conta(origem, destino, valor);

        if (destino.equals("K")){
            System.out.printf("Resultado: %.4f K%n", resultado);
        }else { //Conversão de C e F
            System.out.printf("Resultado: %.2f K%n", resultado);
        }

        sc.close();
    }

    //validação do Kelvin, Célcius e Fahrenheit
    public static boolean unidade(String u) {
        return u.equals("C") || u.equals("F") || u.equals("K");
    }

    //conta
    public static boolean temperatura(String unidade, double valor) {
        switch (unidade) {
            case "C":
                return valor >= -273.15;
            case "F":
                return valor >= -459.67;
            case "K":
                return valor >= 0;
            default:
                return false; //interromper a exercução e cancelar o comportamento padrão
        }
    }

    public static double conta(String origem, String destino, double v) {

        double celsius;
        switch (origem) {
            case "C":
                celsius = 0;
                break;
            case "F":
                celsius = (0 - 32) * 5 / 9;
                break;
            case "K":
                celsius = 0 - 273.15;
                break;
            default:
                throw new IllegalArgumentException(); //validar entradas
        }

        switch (destino) {
            case "C":
                return celsius;
            case "F":
                return (celsius * 9 / 5) + 32;
            case "K":
                return celsius + 273.15;
            default:
                throw new IllegalArgumentException(); //validar entradas
        }
    }
}