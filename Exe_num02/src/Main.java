import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ConversorMoeda ConversorMoeda = new ConversorMoeda();

        String opecao;

        do{
            System.out.print("Oq deseja converter Dolar ou Real: ");
            opecao = scanner.next();
            if(opecao.equalsIgnoreCase("Dolar")){
                System.out.print("Digite um Valor: ");
                int valor = scanner.nextInt();
                System.out.printf("Valor da conversão de dolar para real %.2f\n",
                        ConversorMoeda.DolarPraReal(valor));
            } else if(opecao.equalsIgnoreCase("Real")) {
                System.out.print("Digite um Valor: ");
                int valor = scanner.nextInt();
                System.out.printf("Valor da conversão de dolar para real %.2f\n",
                        ConversorMoeda.RealPraDolar(valor));
            }
            System.out.print("Deseja converter novamente?? ");
            opecao = scanner.next();
        }while(!opecao.equalsIgnoreCase("Não"));

    }
}