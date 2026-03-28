import java.util.Locale;
import java.util.Scanner;

public class Calculadora {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int opcao = Integer.parseInt(sc.nextLine());

        if (opcao < 0 || opcao >= 8){
            System.out.println("Opção inválida!");
            return;
        }

        if (opcao == 7){
            System.out.println("Saindo do programa");
            return;
        }

        float valor1 = Float.parseFloat(sc.nextLine().replace(",", "."));
        float valor2 = Float.parseFloat(sc.nextLine().replace(",", "."));

        float resultado = 0;

        if (opcao == 1){
            resultado = valor1 + valor2;
        }else if (opcao == 2){
            resultado = valor1 - valor2;
        }else if (opcao == 3){
            resultado = valor1 * valor2;
        }else if (opcao == 4){
            resultado = valor1 / valor2;
        }else if (opcao == 5){
            resultado = valor1 % valor2;
        }else { // opcao == 6
            resultado = (float) Math.pow(valor1, valor2);
        }

        if (valor2 == 0){
            System.out.println("Não é possível dividir por zero");
            return;
        }

        if (resultado == Math.floor(resultado)){
            System.out.println((int) resultado);
        }else{
            System.out.printf(Locale.US, "%.4f%n" , resultado);
        }
    }
}
