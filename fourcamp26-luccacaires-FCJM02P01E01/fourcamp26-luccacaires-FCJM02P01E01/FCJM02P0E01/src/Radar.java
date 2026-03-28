public class Radar {

    private int velocidadeMaxima;
    private int totalInfracoes;

    public int getVelocidadeMaxima() {
        return velocidadeMaxima;
    }

    public void setVelocidadeMaxima(int velocidadeMaxima) {
        this.velocidadeMaxima = velocidadeMaxima;
    }

    public int getTotalInfracoes() {
        return totalInfracoes;
    }

    public void analisar(Veiculo v) {

        if (v.isEletrico()) {
            System.out.println("Carro elétrico não toma multa.");
        }
        else if (v.getVelocidade() > velocidadeMaxima) {

            totalInfracoes++;

            System.out.println("VOCÊ TOMOU MULTA!!!!!");
            System.out.println("Placa: " + v.getPlaca());
            System.out.println("Velocidade: " + v.getVelocidade());
        }
        else {
            System.out.println("Velocidade dentro do limite");
        }

    }

    public void listarInfracoes() {

        System.out.println("Total de infrações: " + totalInfracoes);

    }
}