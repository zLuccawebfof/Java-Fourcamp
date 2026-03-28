public class CorSemaforo1 {
    public static void main(String[] args) {

        for (CorSemaforo cor : CorSemaforo.values()) {
            System.out.println("Cor: " + cor);
            System.out.println("Tempo: " + cor.getTempo() + " segundos");
            System.out.println("Comportamento: " + cor.getComportamento());
            System.out.println("---------------------------");
        }
    }
}
