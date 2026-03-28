public class Plano {
    private static int contador = 1;
    private int id;
    private String nome;
    private int dispositivos;
    private int qualidade;
    private double precoPorDispositivo;

    public Plano(String nome, int dispositivos, int qualidade, double preco) {
        this.id = contador++;
        this.nome = nome;
        this.dispositivos = dispositivos;
        this.qualidade = qualidade;
        this.precoPorDispositivo = preco;
    }

    public double calcularPrecoTotal() {
        return dispositivos * qualidade * precoPorDispositivo;
    }

    @Override
    public String toString() {
        return nome +
                " | Dispositivos: " + dispositivos +
                " | Qualidade: " + qualidade +
                " | Preço total: R$ " + calcularPrecoTotal();
    }

    public int getId() {
        return id;
    }
}