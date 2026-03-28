package br.com.foursys;

import br.com.foursys.domain.animal.Animal;
import br.com.foursys.domain.animal.Cachorro;
import br.com.foursys.domain.animal.Gato;
import br.com.foursys.domain.funcionario.Funcionario;
import br.com.foursys.service.GerenciadorAgenda;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.*;

import static br.com.foursys.domain.agenda.HorarioAgenda.hora;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        List<Funcionario> funcionarios = cargaFuncionarios();
        List<Animal> animais = new ArrayList<Animal>();
        GerenciadorAgenda service = new GerenciadorAgenda();

        int opcao;

        do {
            System.out.println("1 - Cadastrar animal");
            System.out.println("2 - Agendar serviço");
            System.out.println("0 - Sair");

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {

                case 1:
                    cadastrarAnimal(animais);
                    break;

                case 2:
                    agendar(animais, funcionarios, service);
                    break;

                case 0:
                    System.out.println("Encerrando");
                    break;

                default:
                    System.out.println("Opção inválida");
            }

        } while (opcao != 0);
    }

    public static void cadastrarAnimal(List<Animal> lista) {

        System.out.println("1 - Cachorro");
        System.out.println("2 - Gato");
        int tipo = sc.nextInt();
        sc.nextLine();

        System.out.print("Nome: ");
        String nome = sc.nextLine();

        System.out.print("Idade: ");
        int idade = sc.nextInt();

        System.out.print("Tipo pelo (1 - Sem pelo, 2 - Curto, 3 - Médio, 4 - Grande): ");
        int pelo = sc.nextInt();
        sc.nextLine();

        System.out.print("Nome do dono: ");
        String dono = sc.nextLine();

        if (tipo == 1) {
            System.out.print("Porte (1 - Pequeno, 2 - Medio, 3 - Grande, 4 - Gigante): ");
            int porte = sc.nextInt();

            lista.add(new Cachorro(nome, idade, pelo, dono, porte));
        }

        if (tipo == 2) {
            System.out.print("Acostumado com água? (true/false): ");
            boolean agua = sc.nextBoolean();

            lista.add(new Gato(nome, idade, pelo, dono, agua));
        }

        System.out.println("Animal cadastrado!");
    }

    public static void agendar(
            List<Animal> animais,
            List<Funcionario> funcionarios,
            GerenciadorAgenda service
    ) {

        if (animais.isEmpty()) {
            System.out.println("Cadastre um animal primeiro!");
            return;
        }

        for (int i = 0; i < animais.size(); i++) {
            System.out.println(i + " - " + animais.get(i).getNome());
        }

        int escolha = sc.nextInt();
        Animal animal = animais.get(escolha);

        System.out.println("1 - Banho");
        System.out.println("2 - Tosa");
        System.out.println("3 - Banho e Tosa");
        int esp = sc.nextInt();
        sc.nextLine();

        System.out.print("Digite data (dd/MM/yyyy HH:mm): ");
        String entrada = sc.nextLine();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"); //Ele define como a data está escrita em texto.
        LocalDateTime local = LocalDateTime.parse(entrada, formatter); //É uma data e hora sem fuso horário.
        OffsetDateTime horario = local.atOffset(ZoneOffset.of("-03:00")); //É uma data e hora com offset de fuso horário.

        // Aqui verificamos se o horário está dentro do funcionamento do petshop
        if (!hora(horario)) {
            System.out.println("Horário inválido! Funcionamento: 08h às 18h");
            return;
        }

        try {

            double preco = service.calcularPreco(esp, animal);
            System.out.println("Preço: R$ " + preco);

            System.out.print("Deseja continuar? (s/n): ");
            String confirm = sc.nextLine();

            if (!confirm.equalsIgnoreCase("s")) return;

            Funcionario f = service.buscarFuncionarioDisponivelPorEspecialidade(
                    funcionarios, esp, horario, animal
            );

            if (esp == 1) {
                f.darBanho(animal);
            }

            if (esp == 3) {
                f.darBanho(animal);
                f.tosar(animal);
            }

            service.agendar(horario, animal, f);

        } catch (RuntimeException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    public static List<Funcionario> cargaFuncionarios() {

        List<Funcionario> lista = new ArrayList<Funcionario>();

        lista.add(new Funcionario("Maria", true, true, 100));
        lista.add(new Funcionario("Elizeu", false, true, 2));
        lista.add(new Funcionario("Jones", true, true, 0));

        return lista;
    }
}