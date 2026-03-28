public class Conta {
    private int numero;
    private String titular;
    private double saldoInc;

    public Conta(int numero, String titular, double saldoInc) {
        this.numero = numero;
        this.titular = titular;
        this.saldoInc = saldoInc;
    }

    public int getNumero(){
        return numero;
    }

    public String getTitular(){
        return titular;
    }

    public double getSaldoInc(){
        return saldoInc;
    }

    public void exibirTexto() {
        System.out.println("-----Conta--------" + "\nNumero: " + numero + "\nTitular:" + titular + "\nSaldo Inicial: " + saldoInc);
    }
}
