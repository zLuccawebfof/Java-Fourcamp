import java.util.Scanner;

public class Filtro {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String palavra = sc.nextLine();

        StringBuilder filtrada = new StringBuilder();

        for (int i = 0; i < palavra.length(); i++) {
            char c = palavra.charAt(i);

            if (c <= 127) {
                System.out.println(c);
                filtrada.append(c);
            }
        }

        System.out.println(filtrada.toString());

        sc.close();
    }
}

