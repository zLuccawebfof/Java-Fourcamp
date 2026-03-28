import java.util.*;

public class Main {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        LinkedList<Usuario> usuarios = cargaUsuarios();
        LinkedList<Plano> planos = cargaPlanos();
        LinkedList<ItemCatalogo> catalogo = cargaCatalogo();

        Usuario usuarioLogado = null;

        try {
            System.out.println("Digite login (username/email): ");
            String login = sc.nextLine();

            System.out.println("Digite senha: ");
            String senha = sc.nextLine();

            validarLogin(login, senha);

            for (Usuario u : usuarios) {
                if ((u.getUsername().equals(login) || u.getEmail().equals(login))
                        && u.getSenha().equals(senha)) {
                    usuarioLogado = u;
                    break;
                }
            }

            if (usuarioLogado == null) {
                throw new LoginInvalidoException("Usuário não encontrado!");
            }

        } catch (LoginInvalidoException e) {
            System.out.println(e.getMessage());
            return;
        }

        int opcao;

        do {
            System.out.println("===== MENU =====");
            System.out.println("1 - Ver planos");
            System.out.println("2 - Assinar plano");
            System.out.println("3 - Ver assinatura");
            System.out.println("4 - Cancelar assinatura");
            System.out.println("0 - Sair");

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {

                case 1:
                    for (Plano p : planos) {
                        System.out.println(p);
                    }

                    System.out.println("\n======================== Catalogo =============================\n");
                    for (ItemCatalogo item : catalogo) {
                        System.out.println(item);
                    }
                    break;

                case 2:
                    if (usuarioLogado.temAssinaturaAtiva()) {
                        System.out.println("Você já possui assinatura ativa!");
                        break;
                    }

                    for (Plano p : planos) {
                        System.out.println(p);
                    }

                    System.out.println("Escolha o ID do plano:");
                    int idPlano = sc.nextInt();
                    sc.nextLine();

                    Plano escolhido = null;
                    for (Plano p : planos) {
                        if (p.getId() == idPlano) {
                            escolhido = p;
                        }
                    }

                    if (escolhido == null) {
                        System.out.println("Plano inválido!");
                        break;
                    }

                    System.out.println("Deseja contratar? (s/n)");
                    String resp = sc.nextLine();

                    if (resp.equalsIgnoreCase("s")) {
                        double valor = escolhido.calcularPrecoTotal();

                        System.out.println("1 - Cartão");
                        System.out.println("2 - PIX");
                        int pagamento = sc.nextInt();
                        sc.nextLine();

                        MetodoPagamento metodo;

                        if (pagamento == 1) {
                            System.out.println("Número:");
                            String num = sc.nextLine();
                            System.out.println("Nome:");
                            String nome = sc.nextLine();
                            System.out.println("Validade:");
                            String val = sc.nextLine();
                            System.out.println("CVV:");
                            String cvv = sc.nextLine();

                            metodo = new PagamentoCartao(num, nome, val, cvv);

                        } else {
                            System.out.println("Chave PIX:");
                            String chave = sc.nextLine();
                            metodo = new PagamentoPix(chave);
                        }

                        metodo.pagar(valor);

                        usuarioLogado.setAssinatura(new Assinatura(escolhido));
                        System.out.println("Assinatura criada com sucesso!");
                    }

                    break;

                case 3:
                    if (usuarioLogado.getAssinatura() == null) {
                        System.out.println("Sem assinatura.");
                    } else {
                        System.out.println(usuarioLogado.getAssinatura());
                    }
                    break;

                case 4:
                    if (usuarioLogado.temAssinaturaAtiva()) {
                        usuarioLogado.getAssinatura().cancelar();
                        System.out.println("Assinatura cancelada.");
                    } else {
                        System.out.println("Não há assinatura ativa.");
                    }
                    break;
            }

        } while (opcao != 0);
    }

    public static void validarLogin(String login, String senha) throws LoginInvalidoException {
        if (!login.matches("^[a-zA-Z0-9@.\\-]{8,64}$")) {
            throw new LoginInvalidoException("Login inválido!");
        }
        if (!senha.matches("^[a-zA-Z0-9@$%&]{8,32}$")) {
            throw new LoginInvalidoException("Senha inválida!");
        }
    }


    public static LinkedList<Usuario> cargaUsuarios() {
        LinkedList<Usuario> lista = new LinkedList<>();
        lista.add(new Usuario("NicholasFuchs", "nicholas.fuchs@teste.com.br", "Senha123"));
        lista.add(new Usuario("GeronimoSilva", "GeronimoSilva@teste.com.br", "SenhaMuito$3gur@"));
        return lista;
    }

    public static LinkedList<Plano> cargaPlanos() {
        LinkedList<Plano> lista = new LinkedList<>();
        lista.add(new Plano("Plano Base", 1, 1, 14.99));
        lista.add(new Plano("Plano Família", 5, 2, 6.00));
        lista.add(new Plano("Plano Full HD", 1, 3, 25.00));
        lista.add(new Plano("Plano Ultra", 5, 4, 10.00));
        return lista;
    }

    public static LinkedList<ItemCatalogo> cargaCatalogo() {
        LinkedList<ItemCatalogo> lista = new LinkedList<>();
        lista.add(new Serie("Breaking Bad", "Breaking Bad narra a transformação de Walter White, um professor de química frustrado.", 62));
        lista.add(new Filme("Procurando Nemo", "Em seu primeiro dia de aula, Nemo é capturado por um mergulhador e acaba no aquário de um dentista.", 100));
        return lista;
    }
}