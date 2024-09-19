package com.example.IMC2.service;

import org.springframework.stereotype.Controller;

import java.util.ArrayList;
import java.util.Random;

@Controller
public class S_Sorteador {
    public static ArrayList<Integer> realizarSorteios(int qtd,
                                                      int min,
                                                      int max){
        Random random = new Random();
        ArrayList<Integer> resultado = new ArrayList<>();
        for (int i = 0; i < qtd; i++) {
            resultado.add(random.nextInt(min,max+1));
        }
        return resultado;
    }
}
