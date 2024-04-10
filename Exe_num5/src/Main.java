import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        Quarto[] quartos = new Quarto[5];

        for(int i=0; i<quartos.length; i++){
            int num = scanner.nextInt();
            String nome = scanner.next();
            quartos[i] = new Quarto(num, nome);
        }

        for(int i=0; i<quartos.length; i++){
            System.out.println("Número do Quarto: " + quartos[i].getNumQuarto());
            System.out.println("Nome do Hóspede: " + quartos[i].getNomeHospede());
        }
    }
}