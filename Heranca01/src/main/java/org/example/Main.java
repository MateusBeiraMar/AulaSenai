package org.example;

public class Main {
    public static void main(String[] args) {
        Cachorro cachorro = new Cachorro();
        Gato gato = new Gato();

        Pet pet = cachorro;
        pet.falar();

        pet = gato;
        pet.falar();

    }
}