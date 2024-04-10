import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner scaner = new Scanner(System.in);
        double soma, num, num2;

        System.out.print("Digite um num: ");
        num = scaner.nextDouble();

        System.out.print("Digite outro num: ");
        num2 = scaner.nextDouble();

        soma = num + num2;

        System.out.printf("Soma = %.2f",soma);
    }

}