package com.example.IMC2.model;

public class M_Imc {
    private float imc;
    private String classificacao;

    public M_Imc(float imc, String classificacao) {
        this.imc = imc;
        this.classificacao = classificacao;
    }

    public float getImc() {
        return imc;
    }

    public void setImc(float imc) {
        this.imc = imc;
    }

    public String getClassificacao() {
        return classificacao;
    }

    public void setClassificacao(String classificacao) {
        this.classificacao = classificacao;
    }
}
