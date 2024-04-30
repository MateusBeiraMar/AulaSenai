package org.example;

import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void exercicio1(int[] vetor, int[] vetor1) {
        Random random = new Random();

        for (int i = 0; i < vetor.length; i++) {
            vetor[i] = random.nextInt(100);
            vetor1[(vetor.length - 1) - i] = vetor[i];
        }

        System.out.printf("Media Vetor 0: %f\n", mediaVetor(vetor));
        System.out.printf("Media Vetor 1: %f\n", mediaVetor(vetor1));
    }

    public static void imprimeVetor(int[] vetor) {
        for (int i = 0; i < vetor.length; i++) {
            System.out.printf("Vetor %d Valor %d\n", i + 1, vetor[i]);
        }
        System.out.println();
    }

    public static void exercicio2() {
        String[] nomes = new String[6];
        int indiceNomeLongo = 0;
        int indiceNomeCurto = 0;

        Scanner scanner = new Scanner(System.in);

        for (int i = 0; i < nomes.length; i++) {
            nomes[i] = scanner.next();

            if (nomes[i].length() > nomes[indiceNomeLongo].length()) {
                indiceNomeLongo = i;
            }

            if (nomes[i].length() < nomes[indiceNomeCurto].length()) {
                indiceNomeCurto = i;
            }
        }

        System.out.println("Nome mais longo: " + nomes[indiceNomeLongo]);
        System.out.println("Nome mais curto: " + nomes[indiceNomeCurto]);

        System.out.println();

        System.out.println("Digite o nome a ser procurado:");
        String procurarNome = scanner.next();

        int posicao = 0;
        boolean achou = false;

        for (int i = 0; i < nomes.length; i++) {
            if (procurarNome.equalsIgnoreCase(nomes[i])) {
                posicao = i + 1;
                achou = true;
                break;
            }
        }

        if (achou) {
            System.out.printf("Nome encontrado na posição %d%n", posicao);
        } else {
            System.out.println("Nome não encontrado");
        }
    }

    public static int somaVetor(int[] vetor) {
        int soma = 0;

        for (int i = 0; i < vetor.length; i++) {
            soma += vetor[i];
        }

        return soma;
    }

    public static double mediaVetor(int[] vetor) {
        double media = (double) somaVetor(vetor) / vetor.length;
        return media;
    }

    public static void main(String[] args) {
        int[] vetor = new int[10];
        int[] vetor1 = new int[10];

        exercicio1(vetor, vetor1);
        imprimeVetor(vetor);
        imprimeVetor(vetor1);

        exercicio2();
    }
}
