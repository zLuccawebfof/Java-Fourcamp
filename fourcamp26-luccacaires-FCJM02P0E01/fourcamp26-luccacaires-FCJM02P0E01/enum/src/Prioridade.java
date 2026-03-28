public enum Prioridade {

    BAIXA(1),
    MEDIA(2),
    ALTA(3),
    URGENTE(4);

    private final int nivel;

    Prioridade(int nivel) {
        this.nivel = nivel;
    }

    public int getNivel() {
        return nivel;
    }

    public static Prioridade fromNivel(int nivel) {
        for (Prioridade p : Prioridade.values()) {
            if (p.getNivel() == nivel) {
                return p;
            }
        }
        throw new IllegalArgumentException("Nível inválido! Use valores de 1 a 4.");
    }
}

