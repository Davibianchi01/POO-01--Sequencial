import java.util.Scanner;

public class Atividade11 {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Qual é sua altura em metros? ");
        float altura = entrada.nextFloat();

        float pesoIdeal = (float) ((72.7 * altura) - 58);

        System.out.println("Seu peso ideal para esta altura é: " + pesoIdeal + " kg");

        entrada.close();
    }
}