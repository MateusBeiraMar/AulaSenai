import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int[] diasMes = {31,28,31,30,31,30,31,31,30,31,30,31};
        String[] nomeMes = {"Jan","Fev","Mar","Abr","Mai","Jun",
        "Jul","Ago","Set","Out","Nov","Dez"};

        String Mes = scanner.next();
        int Dia = scanner.nextInt();

        for(int i=0, cont =0;i<12;i++){
            if(Mes.equalsIgnoreCase(nomeMes[i])){
                System.out.printf("%d dias se passaram desde o inicio do ano\n", cont+Dia);

            }else{
                cont+=diasMes[i];
            }
        }




    }
}