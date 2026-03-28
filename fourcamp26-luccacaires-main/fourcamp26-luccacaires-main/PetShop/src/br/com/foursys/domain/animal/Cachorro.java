package br.com.foursys.domain.animal;


public class Cachorro extends Animal {
    private int porte;

    public Cachorro(String nome, int idade, int tipoPelo, String dono, int porte) {
        super(nome, idade, tipoPelo, dono);
        this.porte = porte;
    }

    public int getPorte() {
        return porte;
    }
}