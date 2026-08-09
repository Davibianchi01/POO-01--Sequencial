import java.util.Scanner;

public class Atividade4 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite sua primeira nota: ");
        int nota1 = entrada.nextInt();

        System.out.print("Digite sua segunda nota: ");
        int nota2 = entrada.nextInt();

        System.out.print("Digite sua terceira nota: ");
        int nota3 = entrada.nextInt();

        System.out.print("Digite sua quarta nota: ");
        int nota4 = entrada.nextInt();

        int media = (nota1 + nota2 + nota3 + nota4) / 4;

        System.out.print("O valor da média é: " + media);

        entrada.close();
    }
}