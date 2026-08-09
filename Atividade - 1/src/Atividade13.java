import java.util.Scanner;

public class Atividade13 {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite o peso dos peixes (kg): ");
        float peso = entrada.nextFloat();

        float excesso = 0;
        float multa = 0;

        if (peso > 50) {
            excesso = peso - 50;
            multa = excesso * 4;
        }

        System.out.println("Peso dos peixes: " + peso + " kg");
        System.out.println("Excesso: " + excesso + " kg");
        System.out.println("Multa: R$ " + multa);

        entrada.close();
    }
}