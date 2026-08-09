import  java.util.Scanner;

public class Atividade7 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite o tamanho do lado do quadrado: ");
        float tamanho = entrada.nextFloat();

        float area =  tamanho*tamanho;
        System.out.print("A area deste quadrado é:" + area);
    }
}
