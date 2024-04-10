public class Main {
    public static void main(String[] args) {
        Quarto[] hotel = new Quarto[8];
        Quarto quartoUm = new Quarto(Long.parseLong("1"), "Luxuoso",Long.parseLong("2"));
        Quarto quartoDois = new Quarto();
        quartoDois.setId(Long.parseLong("2"));
        quartoDois.setDescricao("Normal");
        quartoDois.setTipo(Long.parseLong("3"));

        hotel[0] = quartoUm;
        hotel[1] = quartoDois;

        for(int i=0;i<hotel.length;i++){
            if(hotel[i] != null){
                System.out.println(hotel[i].getDescricao());
            } else {
                System.out.printf("Quarto num %d interditado\n",i);
            }
        }

    }
}