import java.util.Arrays;
import java.util.Comparator;

import static java.util.Objects.isNull;

public class Pedido {

    private int id;
    private Cliente cliente;
    private Produto[] produtos;

    public Pedido(int id, Cliente cliente, Produto[] produtos) {
        this.id = id;
        this.cliente = cliente;
        this.produtos = produtos;
    }

    public void calcularTotal() {
        float total = 0;
        for (Produto p : produtos) {
            total += p.getPreco();
        }
        System.out.printf(
                "O total do pedido %s, do cliente: %s é de R$ %.2f\n",
                id,
                cliente.getNome(),
                total
        );
        listarProdutos();
    }

    public void listarProdutos() {
        if (isNull(produtos) || produtos.length == 0) {
            System.out.println("Não há produtos para esse pedido");

        } else {
            ordenarProdutos();
            for (Produto produto : produtos) {
                System.out.printf("Produto: %s – Valor: R$ %.2f%n",
                        produto.getNome(),
                        produto.getPreco());
            }
        }
    }

    private void ordenarProdutos() {
        if (produtos != null && produtos.length > 1) {
            Arrays.sort(produtos, Comparator.comparing(Produto::getId));
        }
    }
}


//    private Produto[] ordenarProdutosPorId(Produto[] produtos){
//        final Produto[] arrayOrdenado = new Produto[produtos.length];
//        for(int i = 0; i < produtos.length - 1; i++) {
//            for (int j = 0; j < produtos.length - 1 - i; j++) {
//                final Produto aux = produtos[i];
//
//                if (aux.getId() > produtos[j + 1].getId()) {
//                    produtos[i] = produtos[j + 1];
//                    produtos[j + 1] = aux;
//                }
//            }
//        }
//        return arrayOrdenado;
