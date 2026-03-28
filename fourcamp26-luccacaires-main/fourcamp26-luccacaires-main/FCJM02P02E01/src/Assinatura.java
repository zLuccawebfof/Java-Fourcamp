import java.time.LocalDate;

public class Assinatura {
    private Plano plano;
    private LocalDate dataContratacao;
    private boolean cancelada;

    public Assinatura(Plano plano) {
        this.plano = plano;
        this.dataContratacao = LocalDate.now();
        this.cancelada = false;
    }

    public void cancelar() {
        this.cancelada = true;
    }

    public boolean isCancelada() {
        return cancelada;
    }

    public Plano getPlano() {
        return plano;
    }

    public String toString() {
        return super.toString() + " | Assinatura: " + plano + " | Data: " + dataContratacao;
    }
}