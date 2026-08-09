import java.util.Scanner;

public class Atividade12 {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite sua altura em metros: ");
        float altura = entrada.nextFloat();

        System.out.print("Digite seu sexo (M para homem / F para mulher): ");
        char sexo = entrada.next().toUpperCase().charAt(0);

        float pesoIdeal;

        if (sexo == 'M') {
            pesoIdeal = (float) ((72.7 * altura) - 58);
        } else if (sexo == 'F') {
            pesoIdeal = (float) ((62.1 * altura) - 44.7);
        } else {
            System.out.println("Sexo inválido!");
            entrada.close();
            return;
        }

        System.out.println("Seu peso ideal é: " + pesoIdeal + " kg");

        entrada.close();
    }
}