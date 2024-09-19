package com.example.IMC2.controller;

import com.example.IMC2.service.S_Sorteador;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class C_Sorteador {
    @GetMapping("/sorteador")
    public String getSorteador(){
        return "sorteador/sorteador";
    }

    @PostMapping("/sorteador")
    public String postSorteador(@RequestParam("qtd") int qtd,
                                @RequestParam("min") int min,
                                @RequestParam("max") int max,
                                Model model){
        model.addAttribute("resultados", S_Sorteador.realizarSorteios(qtd, min, max));
        return "sorteador/resultado";
    }

}
