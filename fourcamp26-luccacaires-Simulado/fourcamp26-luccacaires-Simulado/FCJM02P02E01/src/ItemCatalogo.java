public abstract class ItemCatalogo {
    private static int contador = 1;
    protected int id;
    protected String nome;
    protected String sinopse;

    public ItemCatalogo(String nome, String sinopse) {
        this.id = contador++;
        this.nome = nome;
        this.sinopse = sinopse;
    }

    @Override
    public String toString() {
        return id + " - " + nome + ": " + sinopse;
    }
}