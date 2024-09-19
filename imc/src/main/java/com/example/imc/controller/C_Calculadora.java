package com.example.imc.controller;

import com.example.imc.Model.M_Resposta;
import com.example.imc.service.S_Calculadora;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class C_Calculadora {
    @GetMapping("/")
    public String getCalculadora(){
        return "index";
    }

    @PostMapping("/")
    public String postCalculadora(@RequestParam("altura") String altura,
                                  @RequestParam("peso") String peso,
                                  Model model){
        M_Resposta resposta = S_Calculadora.calcularImc(altura,peso);
        if (resposta.isSucesso()){
            model.addAttribute("imc", String.format("%.2f", resposta.getImc()));
            model.addAttribute("classificacao", resposta.getClassificacao());

        }else{
            model.addAttribute("mensagem", resposta.getMensagem());
        }
        model.addAttribute("altura", altura);
        model.addAttribute("peso", peso);

        return "index";
    }


}
