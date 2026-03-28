import java.util.ArrayList;
import java.util.List;

public class Conta {

    private int numero;
    private float saldo;
    private Agencia agencia;
    private List<Transferencia> transferencias;

    public Conta(int numero, float saldo, Agencia agencia) {
        this.numero = numero;
        this.saldo = saldo;
        this.agencia = agencia;
        this.transferencias = new ArrayList<>();
    }

    public String getNumeroFormatado() {
        return String.format("%08d", numero);
    }

    public Agencia getAgencia() {
        return agencia;
    }

    public void fazerTransferencia(Conta destino, float valor) {

        if (valor > this.saldo) {
            System.out.println("Saldo insuficiente");
            return;
        }

        this.saldo -= valor;
        destino.saldo += valor;

        String valorFormatado = String.format("%.2f", valor).replace(".", ",");
        String saldoOrigemFormatado = String.format("%.2f", this.saldo).replace(".", ",");
        String saldoDestinoFormatado = String.format("%.2f", destino.saldo).replace(".", ",");

        System.out.println(
                "Conta: " + getNumeroFormatado() +
                        ", Agência " + agencia.getNumeroFormatado() +
                        " fez uma transferência de R$ " + valorFormatado +
                        " para a Conta: " + destino.getNumeroFormatado() +
                        ", Agência " + destino.getAgencia().getNumeroFormatado()
        );

        System.out.println("Saldo conta origem: R$ " + saldoOrigemFormatado);
        System.out.println("Saldo conta destino: R$ " + saldoDestinoFormatado);
    }
}