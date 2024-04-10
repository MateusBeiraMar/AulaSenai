import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double num, num2, resultado = Double.NaN;

        System.out.print("Digite um num: ");
        num = scanner.nextDouble();

        System.out.print("Digite a operacao: ");
        String operacao = scanner.next();

        System.out.print("Digite outro num: ");
        num2 = scanner.nextDouble();



        Calculadora calc = new Calculadora(num, num2);

        if (operacao.equals("+")) {
            resultado = calc.soma();
        } else if (operacao.equals("-")) {
            resultado = calc.subtracao();
        } else if (operacao.equals("*")) {
            resultado = calc.multiplicacao();
        } else if (operacao.equals("/")) {
            resultado = calc.divisao();
        }

        System.out.printf("Resultado: %.2f", resultado);
    }
}