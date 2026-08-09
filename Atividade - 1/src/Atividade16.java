import java.util.Scanner;

public class Atividade16 {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite a área a ser pintada (m²): ");
        double area = entrada.nextDouble();

        double litros = area / 6;

        int latas = (int) Math.ceil(litros / 18);
        double precoLatas = latas * 80;

        int galoes = (int) Math.ceil(litros / 3.6);
        double precoGaloes = galoes * 25;

        System.out.println("\nOpção 1 - Apenas latas de 18 litros");
        System.out.println("Quantidade de latas: " + latas);
        System.out.println("Preço total: R$ " + precoLatas);

        System.out.println("\nOpção 2 - Apenas galões de 3,6 litros");
        System.out.println("Quantidade de galões: " + galoes);
        System.out.println("Preço total: R$ " + precoGaloes);

        entrada.close();
    }
}