
public class Veiculo {
    private String placa;
    private boolean eletrico;
    private int velocidade;
    private boolean tipo;

    public Veiculo(){
        this.placa = placa;
        this.eletrico = eletrico;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public boolean isEletrico() {
        return eletrico;
    }

    public void setEletrico(boolean eletrico) {
        this.eletrico = eletrico;
    }

    public void setVelocidade(int velocidade) {
        this.velocidade = velocidade;
    }

    public int getVelocidade() {
        return velocidade;
    }

    public void setTipo(boolean tipo) {
        this.tipo = tipo;
    }

    public boolean getTipo() {
        return tipo;
    }
}
