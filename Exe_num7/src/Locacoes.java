import java.time.LocalDate;

public class Locacoes {
    private String NomeHospede;
    private LocalDate dataNascimento;
    private LocalDate DataCheckIn;

    public Locacoes(){
    }

    public String getNomeHospede() {
        return NomeHospede;
    }

    public void setNomeHospede(String nomeHospede) {
        NomeHospede = nomeHospede;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public LocalDate getDataCheckIn() {
        return DataCheckIn;
    }

    public void setDataCheckIn(LocalDate dataCheckIn) {
        DataCheckIn = dataCheckIn;
    }
}
