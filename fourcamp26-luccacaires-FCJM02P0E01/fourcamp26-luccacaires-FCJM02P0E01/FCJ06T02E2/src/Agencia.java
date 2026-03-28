public class Agencia {

    private int numero;

    public Agencia(int numero) {
        this.numero = numero;
    }

    public int getNumero() {
        return numero;
    }

    public String getNumeroFormatado() {
        return String.format("%04d", numero);
    }
}
