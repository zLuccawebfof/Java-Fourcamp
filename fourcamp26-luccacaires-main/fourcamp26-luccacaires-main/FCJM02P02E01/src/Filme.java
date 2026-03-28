public class Filme extends ItemCatalogo {
    private int duracao;

    public Filme(String nome, String sinopse, int duracao) {
        super(nome, sinopse);
        this.duracao = duracao;
    }

    @Override
    public String toString() {
        return super.toString() + " | Duração: " + duracao + " min";
    }
}
