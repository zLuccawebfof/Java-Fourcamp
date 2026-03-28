package br.com.foursys.domain.funcionario;

import br.com.foursys.domain.animal.Animal;

import java.time.Duration;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

public class Funcionario implements Tosador, Lavador {

    private String nome;
    private boolean sabeTosar;
    private boolean sabeBanhar;
    private int qtdBanhos;
    private List<OffsetDateTime> agenda = new ArrayList<>();

    public Funcionario(String nome, boolean sabeTosar, boolean sabeBanhar, int qtdBanhos) {
        this.nome = nome;
        this.sabeTosar = sabeTosar;
        this.sabeBanhar = sabeBanhar;
        this.qtdBanhos = qtdBanhos;
    }

    public String getNome() { return nome; }
    public boolean sabeTosar() { return sabeTosar; }
    public boolean sabeBanhar() { return sabeBanhar; }
    public int getQtdBanhos() { return qtdBanhos; }

    public boolean estaDisponivel(OffsetDateTime horario) {
        for (OffsetDateTime h : agenda) {
            long diff = Math.abs(Duration.between(h, horario).toMinutes());
            if (diff < 60) return false;
        }
        return true;
    }

    public void adicionarHorario(OffsetDateTime horario) {
        agenda.add(horario);
    }

    @Override
    public void tosar(Animal animal) {
        if (!sabeTosar) {
            throw new RuntimeException("Funcionário não sabe tosar");
        }
        System.out.println("Tosando " + animal.getNome() + " - Dono: " + animal.getNomeDono());
    }

    @Override
    public void darBanho(Animal animal) {
        if (!sabeBanhar) {
            throw new RuntimeException("Funcionário não sabe banhar");
        }
        System.out.println("Banho em " + animal.getNome() + " - Dono: " + animal.getNomeDono());
    }
}