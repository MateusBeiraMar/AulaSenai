package com.bss.Sorteador.service;

import com.bss.Sorteador.model.M_Resultado;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Random;

@Service
public class S_Dados {
    public static M_Resultado jogarDados(int dados, int faces){
        Random random = new Random();
        int soma = 0;
        ArrayList<Integer> resultados = new ArrayList<>();

        for (int i = 0; i < dados; i++) {
            int resultado = random.nextInt(faces)+1;
            soma += resultado;
            resultados.add(resultado);
        }

        return new M_Resultado(soma,resultados);
    }
}
