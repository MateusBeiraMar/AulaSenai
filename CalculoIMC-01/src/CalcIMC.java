public class CalcIMC {
    private double peso, altura;

    public void atributos(double peso, double altura){
        this.peso = peso;
        this.altura = altura;
    }

    public double valorIMC(){
        return this.peso / (this.altura * this.altura);
    }

}
