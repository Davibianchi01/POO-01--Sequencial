import java.util.Scanner;

public class Atividade5 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite um valor em metros: ");
        int metro = entrada.nextInt();

        int centimetros = metro * 100;

        System.out.print("O valor em centímetros é: " + centimetros);

        entrada.close();
    }
}