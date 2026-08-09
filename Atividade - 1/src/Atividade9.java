import java.util.Scanner;

public class Atividade9 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite a temperatura em graus Fahrenheit: ");
        float temperaturaFahrenheit = entrada.nextFloat();

        float temperaturaCelsius = (temperaturaFahrenheit - 32) / 1.8f;

        System.out.println("A temperatura em Celsius é: " + temperaturaCelsius);

        entrada.close();
    }
}