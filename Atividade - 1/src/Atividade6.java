import  java.util.Scanner;

public class Atividade6 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite o valor do raio: ");
        float numF = entrada.nextFloat();

        float pi = 3.14F;

        float area = (numF*pi*numF);

        System.out.print("A area deste circulo é:" + area);
    }
}
