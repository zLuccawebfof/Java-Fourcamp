public class Serie extends ItemCatalogo {
    private int episodios;

    public Serie(String nome, String sinopse, int episodios) {
        super(nome, sinopse);
        this.episodios = episodios;
    }

    @Override
    public String toString() {
        return super.toString() + " | Episódios: " + episodios;
    }
}