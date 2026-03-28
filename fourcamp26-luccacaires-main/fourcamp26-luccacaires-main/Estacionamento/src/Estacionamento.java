import java.util.LinkedList;
import java.util.List;

public class Estacionamento {
    private int vagasMaximas;
    private List<Veiculo> veiculos;
    private static int totalVeiculosEntraram = 0;

    public Estacionamento(int vagasMaximas) {
        if (vagasMaximas <= 0) {
            throw new IllegalArgumentException("Quantidade de vagas inválida");
        } else {
            this.vagasMaximas = vagasMaximas;
            this.veiculos = new LinkedList();
        }
    }

    public void registrarEntrada(String placa, String modelo) {
        if (this.veiculos.size() >= this.vagasMaximas) {
            System.out.println("Estacionamento cheio!");
        } else {
            for(Veiculo v : this.veiculos) {
                if (v.getPlaca().equalsIgnoreCase(placa)) {
                    System.out.println("Veículo com essa placa já está estacionado.");
                    return;
                }
            }

            Veiculo novo = new Veiculo(placa, modelo);
            this.veiculos.add(novo);
            ++totalVeiculosEntraram;
            System.out.println("Entrada registrada!");
        }
    }

    public void registrarSaida(String placa) {
        Veiculo encontrado = null;

        for(Veiculo v : this.veiculos) {
            if (v.getPlaca().equalsIgnoreCase(placa)) {
                encontrado = v;
                break;
            }
        }

        if (encontrado != null) {
            this.veiculos.remove(encontrado);
            System.out.println("Saída registrada.");
        } else {
            System.out.println("Veículo não encontrado.");
        }

    }

    public void listarVeiculos() {
        if (this.veiculos.isEmpty()) {
            System.out.println("Nenhum veículo estacionado.");
        } else {
            for(Veiculo v : this.veiculos) {
                System.out.println(v);
            }

        }
    }

    public static int getTotalVeiculosEntraram() {
        return totalVeiculosEntraram;
    }
}


