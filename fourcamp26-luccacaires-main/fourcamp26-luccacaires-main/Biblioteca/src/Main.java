import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Biblioteca biblioteca = new Biblioteca();

        int opcao;

        do{
            System.out.println("=========MENU=========");
            System.out.println("1 - Registrar Livro");
            System.out.println("2 - Registrar Revista");
            System.out.println("3 - Registrar DVD");
            System.out.println("4 - Emprestar Item");
            System.out.println("5 - Devolver Item");
            System.out.println("6 - Listar Itens");
            System.out.println("7 - Mostrar Multas");
            System.out.println("8 - Total de Itens");
            System.out.println("0 - Sair");

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao){

                case 1:
                    System.out.print("Código: ");
                    String codigo = sc.nextLine();

                    System.out.println("Título: ");
                    String titulo = sc.nextLine();

                    System.out.print("Ano: ");
                    int ano = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Autor: ");
                    String autor = sc.nextLine();

                    biblioteca.cadastrarItem(new Livro(codigo,titulo,ano,autor));
                    break;

                case 2:
                    System.out.print("Código: ");
                    codigo = sc.nextLine();

                    System.out.print("Título: ");
                    titulo = sc.nextLine();

                    System.out.print("Ano: ");
                    ano = sc.nextInt();

                    System.out.print("Edição: ");
                    int edicao = sc.nextInt();

                    biblioteca.cadastrarItem(new Revista(codigo,titulo,ano,edicao));
                    break;

                case 3:
                    System.out.print("Código: ");
                    codigo = sc.nextLine();

                    System.out.print("Título: ");
                    titulo = sc.nextLine();

                    System.out.print("Ano: ");
                    ano = sc.nextInt();

                    System.out.print("Duração: ");
                    int duracao = sc.nextInt();

                    biblioteca.cadastrarItem(new DVD(codigo,titulo,ano,duracao));
                    break;

                case 4:
                    System.out.print("Código do item: ");
                    codigo = sc.nextLine();

                    biblioteca.emprestarItem(codigo);
                    break;

                case 5:
                    System.out.print("Código do item: ");
                    codigo = sc.nextLine();

                    System.out.print("Dias de atraso: ");
                    int dias = sc.nextInt();

                    biblioteca.devolverItem(codigo,dias);
                    break;

                case 6:
                    biblioteca.listarItens();
                    break;

                case 7:
                    biblioteca.mostrarTotalMultas();
                    break;

                case 8:
                    System.out.println("Total de itens: " + ItemBiblioteca.getTotalItensCadastrados());
                    break;

                case 0:
                    System.out.println("Encerrando programa");
                    break;

            }

        }while(opcao != 0);
    }
}