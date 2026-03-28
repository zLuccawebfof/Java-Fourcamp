package br.com.foursys.domain.animal;

public class Gato extends Animal {
    private boolean acostumadoAgua;

    public Gato(String nome, int idade, int tipoPelo, String dono, boolean acostumadoAgua) {
        super(nome, idade, tipoPelo, dono);
        this.acostumadoAgua = acostumadoAgua;
    }

    public boolean isAcostumadoAgua() {
        return acostumadoAgua;
    }
}