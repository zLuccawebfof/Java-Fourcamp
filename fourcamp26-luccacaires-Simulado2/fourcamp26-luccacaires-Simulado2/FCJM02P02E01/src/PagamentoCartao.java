public class PagamentoCartao implements MetodoPagamento {
    private String numero;
    private String nome;
    private String validade;
    private String cvv;

    public PagamentoCartao(String numero, String nome, String validade, String cvv) {
        this.numero = numero;
        this.nome = nome;
        this.validade = validade;
        this.cvv = cvv;
    }

    @Override
    public void pagar(double valor) {
        System.out.println("Pagamento com cartão:");
        System.out.println("Número: " + numero);
        System.out.println("Nome: " + nome);
        System.out.println("Valor pago: R$ " + valor);
    }
}