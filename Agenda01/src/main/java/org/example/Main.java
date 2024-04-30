package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[][] agendaCT = new String[4][5];
        String[] diasSemana = {"seg", "ter", "qua", "qui", "sex"};
        String nome = null;
        String dia = null;

        System.out.println("Digite um nome");
        nome = scanner.nextLine();

        while (!nome.equals("")){
            System.out.println("Insira o dia da semana");
            dia = scanner.nextLine();
            boolean diaExiste = false;
            for (int i=0;i < diasSemana.length;i++){
                if (diasSemana[i].equalsIgnoreCase(dia)){
                    diaExiste = true;
                    boolean horarioLivre = false;
                    for (int j=0;j < agendaCT.length;j++){
                        if (agendaCT[j][i] == null){
                            agendaCT[j][i] = nome;
                            horarioLivre = true;
                            break;
                        }
                    }
                    if (!horarioLivre) {
                        System.out.println("Todos os horários para " + dia + " estão ocupados. Por favor, escolha outro dia.");
                    }
                }
            }
            if (!diaExiste) {
                System.out.println("O dia inserido não existe. Por favor, insira um dia válido (seg, ter, qua, qui, sex).");
            }

            System.out.println("\nAgenda:");
            for (int i = 0; i < diasSemana.length; i++) {
                System.out.println("\n" + diasSemana[i].toUpperCase() + ":");
                for (int j = 0; j < agendaCT.length; j++) {
                    if (agendaCT[j][i] != null) {
                        System.out.println((j + 1) + "º horário: " + agendaCT[j][i]);
                    }
                }
            }

            System.out.println("Insira um nome para fazer um novo agendamento ou pressione Enter para sair");
            nome = scanner.nextLine();
        }
    }
}
