public class Despesa {
    String nomeDespesa;
    String descricao;
    double valor;

    public Despesa(){
    }

    public void setNomeDespresa(String nomeDespesa){
        this.nomeDespesa = nomeDespesa;
    }

    public void setDescricao(String descricao){
        this.descricao = descricao;
    }

    public void setValor(double valor){
        this.valor = valor;
    }

    public void exibirInformacoes() {
        System.out.println("Nome da Despesa: " + this.nomeDespesa);
        System.out.println("Descrição: " + this.descricao);
        System.out.println("Valor: R$ " + this.valor);
    }
}
