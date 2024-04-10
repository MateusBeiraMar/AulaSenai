import Entities.Quarto;

import java.util.Scanner;

public class Main {
    public static void MostarMenu(){
        System.out.println("Escolha a opção desejada:\n" +
                "1 - Listar Quartos\n" +
                "2 - Cadastrar novo quarto\n" +
                "3 - Update Quarto\n" +
                "4 - Delete\n" +
                "5 - Encerrar programa");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Quarto met = new Quarto();

        int opcao = 0;
        String descricao;
        long tipo;
        long id;

        while(opcao != 1 && opcao != 2 && opcao !=3 && opcao != 4 && opcao != 5) {
            MostarMenu();
            opcao = sc.nextInt();
            if(opcao != 1 && opcao != 2 && opcao !=3 && opcao != 4 && opcao != 5){
                System.out.println("Opção Inválida Selecione uma das opções abaixo");
            }
        }
        while(opcao == 1 || opcao == 2 || opcao == 3 || opcao == 4 || opcao == 5) {
            switch (opcao){
                case 1:
                    Quarto.listarQuarto();
                    break;
                case 2:
                    System.out.println("Informe a descricao do quarto");
                    descricao = sc.next();
                    System.out.println("Informe o tipo do quarto");
                    tipo = sc.nextLong();
                    Quarto quarto = new Quarto();
                    quarto.setDescricao(descricao);
                    quarto.setTipo(tipo);
                    if(quarto.salvarQuarto()){
                        System.out.println("Quarto salvo com sucesso!");
                    }
                    else{
                        System.out.println("Falha salvar quarto!");
                    }
                    break;
                case 3:
                    System.out.println("Informe a descricao do quarto");
                    descricao = sc.next();
                    System.out.println("Informe o tipo do quarto");
                    tipo = sc.nextLong();
                    System.out.println("Informe o id do quarto");
                    id = sc.nextLong();
                    met.UpdateQuarto(descricao, tipo, id);
                    break;
                case 4:
                    System.out.println("Informe o id do quarto");
                    id = sc.nextLong();
                    met.DeleteQuarto(id);
                    break;
            }

            MostarMenu();
            opcao = sc.nextInt();
            while(opcao != 1 && opcao !=2 && opcao != 3 && opcao != 4 && opcao != 5){
                System.out.println("opção inválida!");
                MostarMenu();
                opcao = sc.nextInt();
            }
        }
    }

}