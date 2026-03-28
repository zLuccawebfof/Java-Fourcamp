public class ItemBiblioteca {
    private String codigo;
    private String titulo;
    private int anoPublicacao;
    private boolean empresta;

    private static int totalItensCadastrados = 0;

    public ItemBiblioteca(String codigo, String titulo, int anoPublicacao){

        if(codigo.isEmpty()){
            throw new IllegalArgumentException("Código não pode ser vazio");
        }

        if(titulo.isEmpty()){
            throw new IllegalArgumentException("Título não pode ser vazio");
        }

        if(anoPublicacao <= 0){
            throw new IllegalArgumentException("Ano inválido");
        }

        this.codigo = codigo;
        this.titulo = titulo;
        this.anoPublicacao = anoPublicacao;
        this.empresta = false;

        totalItensCadastrados++;
    }

    public double calcularMulta(int diasAtraso){
        return 0;
    }

    public void emprestar(){
        empresta = true;
    }

    public void devolver(){
        empresta = false;
    }

    public boolean isEmprestado(){
        return empresta;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getCodigo() {
        return codigo;
    }

    public int getAnoPublicacao() {
        return anoPublicacao;
    }

    public static int getTotalItensCadastrados(){
        return totalItensCadastrados;
    }

    @Override
    public String toString(){
        return getClass().getSimpleName() + " - " + codigo + " - " + titulo + " - " + anoPublicacao + " - " + empresta;
    }


}
