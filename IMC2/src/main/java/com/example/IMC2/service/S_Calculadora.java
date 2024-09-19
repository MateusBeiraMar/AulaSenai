package com.example.IMC2.service;

import com.example.IMC2.model.M_Imc;
import org.springframework.stereotype.Service;

@Service
public class S_Calculadora {
    public static M_Imc calculaIMC(float altura, float peso){
        altura /= 100;
        float imc = peso / (altura * altura);
        String classificacao;

        if (imc < 17){
            classificacao = "bem magro";
        } else if (imc < 20) {
            classificacao = "magro";
        } else if (imc < 25) {
            classificacao = "normal";
        } else if (imc < 30) {
            classificacao = "gordo";
        }else{
            classificacao = "gordasso";
        }

        return new M_Imc(imc,classificacao);
    }
}
