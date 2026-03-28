import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String cpf = sc.nextLine();
        String nome = sc.nextLine();

        final Cliente cliente = new Cliente(cpf,nome);

        int quantidade = sc.nextInt();

        Produto[] produtos = new Produto[quantidade];

        for (int i = 0; i < quantidade; i++){
            int id = sc.nextInt();
            sc.nextLine();

            String nomeCliente = sc.nextLine();
            float preco = sc.nextFloat();
            produtos[i] = new Produto(id, nomeCliente, preco);
        }

        Pedido pedido = new Pedido(1, cliente, produtos);

        pedido.calcularTotal();

        sc.close();
    }
}