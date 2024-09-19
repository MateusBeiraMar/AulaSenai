package com.example.imc.Model;

public class M_Resposta {
    private boolean sucesso;
    private float imc;
    private String classificacao;
    private String mensagem;

    public M_Resposta(boolean sucesso, float imc, String classificacao, String mensagem) {
        this.sucesso = sucesso;
        this.imc = imc;
        this.classificacao = classificacao;
        this.mensagem = mensagem;
    }

    public boolean isSucesso() {
        return sucesso;
    }

    public void setSucesso(boolean sucesso) {
        this.sucesso = sucesso;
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

    public String getMensagem() {
        return mensagem;
    }

    public void setMensagem(String mensagem) {
        this.mensagem = mensagem;
    }
}
