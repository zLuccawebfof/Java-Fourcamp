import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

        if (a == 0 && b == 0) {
            System.out.println("INDEFINIDO");
            return;
        }

        int mdc = calcularMDC(a, b);
        System.out.println("MDC: " + mdc);

        sc.close();
    }

    public static int calcularMDC(int a, int b) {

        a = Math.abs(a);
        b = Math.abs(b);

        while (b != 0) {
            int resto = a % b;
            a = b;
            b = resto;
        }

        return a;
    }
}