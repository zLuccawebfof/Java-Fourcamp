public class PagamentoPix implements MetodoPagamento {
    private String chavePix;

    public PagamentoPix(String chavePix) {
        this.chavePix = chavePix;
    }

    @Override
    public void pagar(double valor) {
        System.out.println("Pagamento via PIX");
        System.out.println("Chave: " + chavePix);
        System.out.println("Valor pago: R$ " + valor);
    }
}