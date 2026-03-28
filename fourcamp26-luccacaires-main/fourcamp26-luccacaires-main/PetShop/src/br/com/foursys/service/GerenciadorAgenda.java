package br.com.foursys.service;

import br.com.foursys.domain.animal.Animal;
import br.com.foursys.domain.animal.Cachorro;
import br.com.foursys.domain.animal.Gato;
import br.com.foursys.domain.funcionario.Funcionario;

import java.time.OffsetDateTime;
import java.util.List;

public class GerenciadorAgenda {

    public Funcionario buscarFuncionarioDisponivelPorEspecialidade(
            List<Funcionario> funcionarios,
            int especialidade,
            OffsetDateTime horario,
            Animal animal
    ) {

        for (Funcionario f : funcionarios) {

            if (!f.estaDisponivel(horario)) continue;

            if (especialidade == 1) {
                if (f.sabeBanhar()) {

                    if (animal instanceof Cachorro) {
                        Cachorro c = (Cachorro) animal;

                        if (c.getTipoPelo() == 3 && f.getQtdBanhos() <= 10) {
                            continue;
                        }
                    }

                    return f;
                }
            }

            if (especialidade == 2) {
                throw new RuntimeException("Não é permitido apenas tosa!");
            }

            if (especialidade == 3) {
                if (f.sabeBanhar() && f.sabeTosar()) {
                    return f;
                }
            }
        }

        throw new RuntimeException("Nenhum funcionário disponível!");
    }

    public double calcularPreco(int especialidade, Animal animal) {

        double preco = 0;

        if (animal instanceof Cachorro) {
            Cachorro c = (Cachorro) animal;

            double precoPelo = 0;

            switch (c.getTipoPelo()) {
                case 1: precoPelo = 10; break;
                case 2: precoPelo = 30; break;
                case 3: precoPelo = 40; break;
                case 4: precoPelo = 60; break;
            }

            double adicional = 1;

            switch (c.getPorte()) {
                case 1: adicional = 1; break;
                case 2: adicional = 1.2; break;
                case 3: adicional = 1.4; break;
                case 4: adicional = 1.8; break;
            }

            preco = precoPelo * adicional;
        }

        if (animal instanceof Gato) {
            Gato g = (Gato) animal;

            preco = 50;

            if (!g.isAcostumadoAgua()) {
                preco += 20;
            }
        }

        if (especialidade == 3) {
            preco += 20;
        }

        return preco;
    }

    public void agendar(OffsetDateTime horario, Animal animal, Funcionario funcionario) {
        funcionario.adicionarHorario(horario);

        System.out.println("Agendamento realizado!");
        System.out.println("Pet: " + animal.getNome());
        System.out.println("Funcionário: " + funcionario.getNome());
        System.out.println("Horário: " + horario);
    }
}