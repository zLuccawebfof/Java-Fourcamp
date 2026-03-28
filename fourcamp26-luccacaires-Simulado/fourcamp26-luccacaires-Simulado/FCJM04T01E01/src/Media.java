import java.util.Locale;
import java.util.Scanner;

public class Media  {
    public static void main(String[] args) {
        Scanner leitorTeclado = new Scanner(System.in);

        float nota1 = leitorTeclado.nextFloat();
        float nota2 = leitorTeclado.nextFloat();
        float nota3 = leitorTeclado.nextFloat();
        float nota4 = leitorTeclado.nextFloat();

        float media = (nota1 + nota2 + nota3 + nota4) / 4;

        System.out.printf("%.2f%n", media);
    }
}