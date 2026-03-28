import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;

public class Veiculo {
    private String placa;
    private String modelo;
    private OffsetDateTime horaEntrada;
    private static final DateTimeFormatter FORMATADOR = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    public Veiculo(String placa, String modelo) {
        if (placa != null && !placa.isBlank()) {
            if (modelo != null && !modelo.isBlank()) {
                this.placa = placa;
                this.modelo = modelo;
                this.horaEntrada = OffsetDateTime.now();
            } else {
                throw new IllegalArgumentException("Modelo não pode ser vazio");
            }
        } else {
            throw new IllegalArgumentException("Placa não pode ser vazia");
        }
    }

    public String getPlaca() {
        return this.placa;
    }

    public String toString() {
        String var10000 = this.placa;
        return var10000 + " - " + this.modelo + " - " + FORMATADOR.format(this.horaEntrada);
    }
}
