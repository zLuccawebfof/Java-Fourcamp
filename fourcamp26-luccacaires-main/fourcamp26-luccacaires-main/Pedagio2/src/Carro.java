public class Carro extends Veiculo {

    public Carro(String placa, String modelo, int eixos) {
        super(placa, modelo, eixos);
    }

    @Override
    public double calcularTarifa() {
        return 12.0;
    }
}