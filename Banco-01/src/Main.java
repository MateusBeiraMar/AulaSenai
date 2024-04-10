import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        double valor;
        String opcao;

        Scanner scanner = new Scanner(System.in);

        Conta_Bancaria operacoes_banco = new Conta_Bancaria();

        do {

            System.out.print("Deseja depositar, sacar, saber seu saldo ou encerar: ");
            opcao = scanner.next();

            if (opcao.equals("depositar")) {
                System.out.print("Informe o valor: ");
                valor = scanner.nextDouble();

                operacoes_banco.depositar(valor);

                System.out.printf("%.2f foram depositados da sua conta\n", valor);

            } else if (opcao.equals("sacar")) {
                System.out.print("Informe o valor: ");
                valor = scanner.nextDouble();

                operacoes_banco.sacar(valor);

                System.out.printf("%.2f foram sacados da sua conta\n", valor);

            } else if (opcao.equals("saldo")) {
                System.out.printf("Seu saldo é %.2f\n", operacoes_banco.getsaldo());
            }

        } while (!opcao.equals("encerar"));
    }
}