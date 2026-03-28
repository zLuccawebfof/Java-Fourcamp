import java.util.Scanner;

public class Prioridade1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o nível da prioridade:");
        System.out.println("1 - BAIXA");
        System.out.println("2 - MEDIA");
        System.out.println("3 - ALTA");
        System.out.println("4 - URGENTE");

        int valor = sc.nextInt();

        try {
            Prioridade prioridade = Prioridade.fromNivel(valor);
            System.out.println("Você escolheu: " + prioridade);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}
