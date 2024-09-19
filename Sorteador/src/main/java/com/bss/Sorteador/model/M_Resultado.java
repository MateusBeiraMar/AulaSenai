package com.bss.Sorteador.model;

import java.util.ArrayList;

public class M_Resultado {
    private int soma;
    private ArrayList<Integer> resultados;

    public M_Resultado(int soma, ArrayList<Integer> resultados) {
        this.soma = soma;
        this.resultados = resultados;
    }

    public int getSoma() {
        return soma;
    }

    public void setSoma(int soma) {
        this.soma = soma;
    }

    public ArrayList<Integer> getResultados() {
        return resultados;
    }

    public void setResultados(ArrayList<Integer> resultados) {
        this.resultados = resultados;
    }
}
