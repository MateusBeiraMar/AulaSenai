package org.example;

public class ContaExecutiva extends ContaBancaria{
    private double ValorChequeEspecial;

    public void setValorChequeEspecial(double ValorChequeEspecial) {
        this.ValorChequeEspecial -= ValorChequeEspecial;
    }

    public double getValorChequeEspecial() {
        return ValorChequeEspecial;
    }
}
