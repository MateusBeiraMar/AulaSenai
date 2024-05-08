package org.example;

public class ContaBancaria {
    private double saldo;

    public ContaBancaria() {
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public double getSaldo() {
        return saldo;
    }

    public void Depositar(double ValorDeposito){
        this.saldo += ValorDeposito;
    }

    public void Sacar(double ValorSaque) throws SaldoInsuficienteException {
        this.saldo -= ValorSaque;
        if (ValorSaque > this.saldo){
            throw new SaldoInsuficienteException("Saldo Insuficiente");
        }
    }
}
