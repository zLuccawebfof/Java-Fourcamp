import java.math.BigInteger;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int base = sc.nextInt();
        int expoente = sc.nextInt();

        BigInteger resultado = potencia(base, expoente);
        System.out.println(resultado);


        sc.close();
    }

    public static BigInteger potencia(int a, int b) {

        if (b == 0) {
            return BigInteger.ONE;
        }

        if (b % 2 == 1) {
            return potencia(a,b -1).multiply(BigInteger.valueOf(a));
        } else {
            return potencia(a,b /2).pow(2);
        }
    }
}
