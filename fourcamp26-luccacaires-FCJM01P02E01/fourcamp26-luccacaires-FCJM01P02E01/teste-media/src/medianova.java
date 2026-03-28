import java.util.Scanner;

public class medianova {
    public static void main(String[] args) {
        Scanner leitorTeclado = new Scanner(System.in);

        System.out.println("Digite a primeira nota");
        String valorTextoPrimeiraNota = leitorTeclado.nextLine();

        System.out.println("Digite a segunda nota");
        String valorTextoSegundaNota = leitorTeclado.nextLine();

        //Converti vírgula em ponto, pois o Float.parseFloat necessita de ponto. Se usar vírgula, ele dá erro.
        valorTextoPrimeiraNota = valorTextoPrimeiraNota.replace(',', '.');
        //Converti vírgula em ponto, pois o Float.parseFloat necessita de ponto. Se usar vírgula, ele dá erro.
        valorTextoSegundaNota = valorTextoSegundaNota.replace(',', '.');

        //Estou pegando a representação numérica em texto do valor que eu li e convertendo para seu valor em float
        float valorPrimeiraNota = Float.parseFloat(valorTextoPrimeiraNota);
        //Estou pegando a representação numérica em texto do valor que eu li e convertendo para seu valor em float
        float valorSegundaNota = Float.parseFloat(valorTextoSegundaNota);

        //Cálculo de média seguindo a ordem matemática
        float media = (valorPrimeiraNota + valorSegundaNota) / 2;

        //Formato a string com duas casas decimais usando o texto "A média do aluno é:
        String mediaFormatadaEmString = String.format("A média do aluno é: %.2f", media);
        //Substituo cada vírgula da string formatada por ponto
        mediaFormatadaEmString = mediaFormatadaEmString.replace(',', '.');

        //Mostro o valor completamente formatado
        System.out.println(mediaFormatadaEmString);
    }
}
