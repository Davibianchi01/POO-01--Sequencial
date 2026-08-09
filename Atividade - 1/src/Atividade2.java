import java.util.Scanner;

public class Atividade2 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite um numero: ");
        int numero = entrada.nextInt();

        System.out.print("O numero informado foi: " + numero);

        entrada.close();
    }
}