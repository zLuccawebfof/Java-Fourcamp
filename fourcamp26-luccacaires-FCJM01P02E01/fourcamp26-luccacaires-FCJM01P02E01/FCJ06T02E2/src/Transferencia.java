public class Transferencia {

    private int id;
    private Conta contaOrigem;
    private Conta contaDestino;
    private String descricao;
    private float valor;

    public Transferencia(int id, Conta contaOrigem, Conta contaDestino, String descricao, float valor) {
        this.id = id;
        this.contaOrigem = contaOrigem;
        this.contaDestino = contaDestino;
        this.descricao = descricao;
        this.valor = valor;
    }

    public float getValor() {
        return valor;
    }


}
