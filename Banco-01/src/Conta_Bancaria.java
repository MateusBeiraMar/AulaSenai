public class Conta_Bancaria {
    private double saldo;

    public void depositar(double valor){
        saldo += valor;
    }

    public void sacar(double valor){
        saldo-=valor;
    }

    public double getsaldo(){
        return saldo;
    }



}
