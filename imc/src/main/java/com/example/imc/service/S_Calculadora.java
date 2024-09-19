package com.example.imc.service;

import com.example.imc.Model.M_Resposta;
import org.springframework.stereotype.Service;

@Service
public class S_Calculadora {
    public static M_Resposta calcularImc(String altura, String peso){
        float fAltura = 1;
        float fPeso = 0;
        boolean sucesso = true;
        String mensagem = "";

        try {
            fAltura = Float.parseFloat(altura) / 100;
            if (fAltura <= 0){
                sucesso = false;
                mensagem += "A altura deve ser positiva e maior que 0";
            }
        }catch (Exception e){
            sucesso = false;
            mensagem += "A altura deve ser informada com valor numérico";
        }
        try {
            fPeso = Float.parseFloat(peso);
            if (fPeso <= 0){
                sucesso = false;
                mensagem += " O peso deve ser maior que 0";
            }
        }catch (Exception e){
            sucesso = false;
            mensagem += " O peso deve ser informada com valor numérico";
        }
        if (sucesso){
            float imc = fPeso/(fAltura * fAltura);
            String classificacao = "";
            if (imc < 17){
                classificacao += "Muito abaixo do Peso";
            } else if (imc < 18.5) {
                classificacao += "Abaixo do Peso";
            } else if (imc < 25) {
                classificacao += "Peso Normal";
            } else if (imc < 30) {
                classificacao += "Acima do Peso";
            } else if (imc < 35) {
                classificacao += "Obesidade Grau 1";
            } else if (imc < 40) {
                classificacao += "Obesidade Grau 2";
            } else {
                classificacao += "Obesidade Grau 3";
            }

            return new M_Resposta (sucesso,imc,classificacao,mensagem);
        }

        return new M_Resposta (sucesso,0,null,mensagem);
    }
}
