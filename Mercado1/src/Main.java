import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int quantidade;
        double preco, total;

        Scanner scanner = new Scanner(System.in);

        System.out.print("digitar quantidade: ");
        quantidade = scanner.nextInt();

        System.out.print("digitar preco: ");
        preco = scanner.nextDouble();

        total = preco * quantidade;

        System.out.printf("Total: %.2f", total);
    }
}