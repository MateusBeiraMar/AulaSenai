import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        double peso, altura;

        Scanner scanner = new Scanner(System.in);

        CalcIMC IMC = new CalcIMC();

        System.out.print("Informe o Peso: ");
        peso = scanner.nextDouble();

        System.out.print("Informe o Altura: ");
        altura = scanner.nextDouble();

        IMC.atributos(peso, altura);

        System.out.printf("IMC: %f", IMC.valorIMC());

    }
}