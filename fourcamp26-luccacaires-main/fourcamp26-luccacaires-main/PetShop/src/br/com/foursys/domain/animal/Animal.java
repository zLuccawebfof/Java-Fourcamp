package br.com.foursys.domain.animal;

public abstract class Animal {
    private static int COUNTER = 1;

    protected int id;
    protected String nome;
    protected int idade;
    protected int tipoPelo;
    protected String nomeDono;

    public Animal(String nome, int idade, int tipoPelo, String nomeDono) {
        this.id = COUNTER++;
        this.nome = nome;
        this.idade = idade;
        this.tipoPelo = tipoPelo;
        this.nomeDono = nomeDono;
    }

    public String getNome() { return nome; }
    public String getNomeDono() { return nomeDono; }
    public int getTipoPelo() { return tipoPelo; }
}