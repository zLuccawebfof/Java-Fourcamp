public class Livro extends  ItemBiblioteca{
    private String autor;

    public Livro(String codigo, String titulo, int anoPublicacao, String autor) {
        super(codigo, titulo, anoPublicacao);
        this.autor = autor;
    }

    @Override
    public double calcularMulta(int diasAtraso) {
        double valor = diasAtraso * 1.75;
        return valor;
    }


}
