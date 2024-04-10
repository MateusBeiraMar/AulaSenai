import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locacoes[] locacao = new Locacoes[8];
        Scanner scanner = new Scanner(System.in);

        System.out.println("Deseja fazer uma locação?");
        String opcao = scanner.next();

        while(!opcao.equals("nao")){
            System.out.println("Escolha o Quarto q Desejar");
            int numQuato = scanner.nextInt();

            if (locacao[numQuato] != null){
                System.out.println("Quarto Ocupado");
            } else {
                locacao[numQuato] = new Locacoes();

                System.out.println("Informe o Nome do Hospede");
                String NomeHopsede = scanner.next();
                locacao[numQuato].setNomeHospede(NomeHopsede);

                System.out.println("Informe a Data de Nascimento do Hospede");
                String dataNascimento = scanner.next();
                locacao[numQuato].setDataNascimento(LocalDate.parse(dataNascimento));

                System.out.println("Informe a Data do CheckIn");
                String DataCheckIn = scanner.next();
                locacao[numQuato].setDataCheckIn(LocalDate.parse(DataCheckIn));
            }
            System.out.println("Deseja fazer outra locação?");
            opcao = scanner.next();
        }
        for(int i=0;i<locacao.length;i++){
            if (locacao[i] != null){
                System.out.println("Nome do Hospede "
                        + locacao[i].getNomeHospede() + " Data de Nascimento "
                        + locacao[i].getDataNascimento() + " Data de CheckIn "
                        + locacao[i].getDataCheckIn());
            }
        }
    }
}
