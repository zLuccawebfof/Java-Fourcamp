import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private List<ItemBiblioteca> itens = new ArrayList<>();
    private double totalMultas = 0;

    public void cadastrarItem(ItemBiblioteca item){
        itens.add(item);
    }

    public void emprestarItem(String codigo){

        for(ItemBiblioteca item : itens){

            if(item.getCodigo().equals(codigo)){

                if(item.isEmprestado()){
                    System.out.println("O item informado já está emprestado.");
                    return;
                }

                item.emprestar();
                System.out.println("Item emprestado com sucesso.");
                return;
            }
        }

        System.out.println("Item não encontrado.");
    }

    public void devolverItem(String codigo, int diasAtraso){

        for(ItemBiblioteca item : itens){

            if(item.getCodigo().equals(codigo)){

                item.devolver();
                double multa = item.calcularMulta(diasAtraso);
                totalMultas += multa;

                System.out.printf("Item devolvido com sucesso. Multa: R$ %.2f\n", multa);
                return;
            }
        }

        System.out.println("Item não encontrado.");
    }

    public void listarItens(){

        for(ItemBiblioteca item : itens){
            System.out.println(item);
        }
    }

    public void mostrarTotalMultas(){
        System.out.printf("Total de Multas: R$ %.2f\n", totalMultas);
    }
}