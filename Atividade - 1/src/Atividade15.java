import java.util.Scanner;

public class Atividade15 {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite a área a ser pintada (m²): ");
        double area = entrada.nextDouble();

        double litros = area / 3;

        int latas = (int) Math.ceil(litros / 18);

        double precoTotal = latas * 80;

        System.out.println("\nResultado:");
        System.out.println("Quantidade de latas: " + latas);
        System.out.println("Preço total: R$ " + precoTotal);

        entrada.close();
    }
}