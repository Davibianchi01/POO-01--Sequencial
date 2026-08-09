import java.util.Scanner;

public class Atividade14 {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.print("Quanto você ganha por hora? R$ ");
        float valorHora = entrada.nextFloat();

        System.out.print("Quantas horas você trabalhou no mês? ");
        float horasTrabalhadas = entrada.nextFloat();

        float salarioBruto = valorHora * horasTrabalhadas;

        float impostoRenda = salarioBruto * 0.11f;
        float inss = salarioBruto * 0.08f;
        float sindicato = salarioBruto * 0.05f;

        float descontos = impostoRenda + inss + sindicato;
        float salarioLiquido = salarioBruto - descontos;

        System.out.println("\nFolha de Pagamento");
        System.out.println("+ Salário Bruto : R$ " + salarioBruto);
        System.out.println("- IR (11%)      : R$ " + impostoRenda);
        System.out.println("- INSS (8%)     : R$ " + inss);
        System.out.println("- Sindicato (5%): R$ " + sindicato);
        System.out.println("= Salário Líquido: R$ " + salarioLiquido);

        entrada.close();
    }
}