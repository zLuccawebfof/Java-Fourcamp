public class DVD extends ItemBiblioteca {
    private int duracaoMinutos;

    public DVD(String codigo, String titulo, int anoPublicacao, int duracaoMinutos) {
        super(codigo, titulo, anoPublicacao);
        this.duracaoMinutos = duracaoMinutos;
    }

    @Override
    public double calcularMulta(int diasAtraso) {
        double valor = diasAtraso * 3;
        return valor;
    }

}
