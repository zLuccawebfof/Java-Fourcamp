public class Revista extends ItemBiblioteca{
    private int edicao;

    public Revista(String codigo, String titulo, int anoPublicacao, int edicao) {
        super(codigo, titulo, anoPublicacao);
        this.edicao = edicao;
    }

    @Override
    public double calcularMulta(int diasAtraso) {
        double valor = diasAtraso * 0.75;
        return valor;
    }
}
