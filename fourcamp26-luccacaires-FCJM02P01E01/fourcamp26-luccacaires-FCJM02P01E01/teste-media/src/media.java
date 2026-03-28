import java.util.Scanner;

public class media{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        float valor1 = sc.nextFloat();
        float valor2 = sc.nextFloat();
        float valor3 = sc.nextFloat();
        float valor4 = sc.nextFloat();

        float media = (valor1 + valor2 + valor3 + valor4) / 4;

        System.out.printf("%.2f%n", media);
    }
}
