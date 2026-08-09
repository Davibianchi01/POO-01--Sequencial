import java.util.Scanner;

public class Atividade10 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite o primeiro número inteiro: ");
        int primeiro = entrada.nextInt();

        System.out.print("Digite o segundo número inteiro: ");
        int segundo = entrada.nextInt();

        System.out.print("Digite um número real: ");
        double terceiro = entrada.nextDouble();

        double resultadoA = (primeiro * 2) * (segundo / 2.0);

        double resultadoB = (primeiro * 3) + terceiro;

        double resultadoC = Math.pow(terceiro, 3);

        System.out.println("\nResultados:");
        System.out.println("a) Produto do dobro do primeiro com metade do segundo: " + resultadoA);
        System.out.println("b) Soma do triplo do primeiro com o terceiro: " + resultadoB);
        System.out.println("c) Terceiro elevado ao cubo: " + resultadoC);

        entrada.close();
    }
}