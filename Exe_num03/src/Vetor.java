import java.util.Scanner;

public class Vetor {
    private double[] vetor;

    public Vetor(int Tam) {
        this.vetor = new double[Tam];
    }

    public int getTam(){
        return this.vetor.length;
    }

    public void setValor(int i, double valor) {
        vetor[i] = valor;
    }

}
