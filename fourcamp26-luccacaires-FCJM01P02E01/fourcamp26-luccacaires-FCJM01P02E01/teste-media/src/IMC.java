import java.util.Scanner;

public class IMC {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        String pesoStr = sc.nextLine().replaceAll("[^0-9,.]", "").replace("," , ".");
        String alturaStr = sc.nextLine().replaceAll("[^0-9,.]", "").replace("," , ".");

        float peso = Float.parseFloat(pesoStr);
        float altura = Float.parseFloat(alturaStr);

        float imc = peso / (altura * altura);
        System.out.printf("IMC: %.2f%n", imc);

        if (imc < 18.5){
            System.out.println("Classificação: Abaixo do peso");
        }else if (imc < 24.9){
            System.out.println("Classificação: Peso normal");
        }else if (imc < 29.9){
            System.out.println("Classificação: Sobrepeso");
        }else if (imc < 34.9){
            System.out.println("Classificação: Obesidade grau I");
        }else if (imc < 39.9){
            System.out.println("Classificação: Obesidade grau II");
        }else{
            System.out.println("Classificação: Obesidade grau III");
        }

    }
}