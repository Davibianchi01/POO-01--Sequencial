import java.util.Scanner;

public class Atividade8 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.print("Quanto é o valor da sua hora? ");
        float hora = entrada.nextFloat();

        System.out.print("Quantas horas você trabalhou? ");
        float horasTrabalhadas = entrada.nextFloat();

        float salarioFinal = hora * horasTrabalhadas;

        System.out.print("Seu salário é: R$ " + salarioFinal);

        entrada.close();
    }
}