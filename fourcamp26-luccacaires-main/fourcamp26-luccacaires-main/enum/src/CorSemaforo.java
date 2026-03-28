public enum CorSemaforo {

    VERDE(60),
    AMARELO(5),
    VERMELHO(45);

    private final int tempo;

    CorSemaforo(int tempo) {
        this.tempo = tempo;
    }

    public int getTempo() {
        return tempo;
    }

    public String getComportamento() {
        switch (this) {
            case VERDE:
                return "Siga pra frente.";
            case AMARELO:
                return "Reduza a velocidade.";
            case VERMELHO:
                return "Pare.";
            default:
                return "";
        }
    }
}
