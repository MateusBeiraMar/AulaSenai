public class Calculadora {
    private double num;
    private double num2;

    public Calculadora(double valor, double valor2) {
        this.num = valor;
        this.num2 = valor2;
    }

    public double soma(){
        return this.num + this.num2;
    }

    public double subtracao(){
        return this.num - this.num2;
    }

    public double multiplicacao(){
        return this.num * this.num2;
    }

    public double divisao(){
        return this.num / this.num2;
    }

}