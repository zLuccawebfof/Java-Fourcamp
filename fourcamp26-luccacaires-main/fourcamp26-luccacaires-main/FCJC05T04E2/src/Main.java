import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String entrada = sc.nextLine();

        StringBuilder resultado = new StringBuilder();

        for (int i = 0; i < entrada.length(); i++) {
            char c = entrada.charAt(i);

            if (c == '@') {
                break;
            }

            resultado.append(c);
        }

        System.out.print(resultado.toString());
        sc.close();
    }
}
