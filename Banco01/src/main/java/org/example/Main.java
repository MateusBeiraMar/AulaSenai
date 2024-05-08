package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ContaBancaria contaBancaria = new ContaBancaria();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Informe o Nome do Cliente");
        String nomeCliente = scanner.next();

        while (true){
            System.out.println("\nEscolha uma das opções a seguir");
            System.out.println("1 - Depositar\n2 - Sacar\n3 - Sair\n");
            int opcao = scanner.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("\nInforme o Valor do Depósito");
                    contaBancaria.Depositar(scanner.nextDouble());
                    System.out.println("Saldo do Cliente " + nomeCliente + " " + contaBancaria.getSaldo());
                    break;
                case 2:
                    System.out.println("\nInforme o Valor do Saque");
                    try {
                        contaBancaria.Sacar(scanner.nextDouble());
                    } catch (SaldoInsuficienteException e) {
                        throw new RuntimeException(e);
                    }
                    System.out.println("Saldo do Cliente " + nomeCliente + " " + contaBancaria.getSaldo());
                    break;
                case 3:
                    System.out.println("\nInforme o Nome do Cliente");
                    nomeCliente = scanner.next();
                    contaBancaria.setSaldo(0.0);
                    break;
            }

        }
    }
}