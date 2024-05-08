package org.example;

public class Pet extends Bicho {
    String nome;

    public Pet(){
        setNome("");
    }

    public void falar(){
        System.out.println(".");
    }

    public Pet(String nome){
        setNome(nome);
    }

    public void setNome(String nome){
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }
}
