public class Quarto {
    private int NumQuarto;
    private String NomeHospede;

    public Quarto(int num, String nome){
        this.NumQuarto = num;
        this.NomeHospede = nome;
    }

    public int getNumQuarto(){
        return this.NumQuarto;
    }

    public String getNomeHospede (){
        return this.NomeHospede;
    }
}
