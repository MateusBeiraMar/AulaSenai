package com.bss.Sorteador.controller;

import com.bss.Sorteador.service.S_Dados;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class C_Dados {
    @GetMapping("/")
    public String getHome(){
        return "index";
    }

    @PostMapping("/")
    public String getResultados(@RequestParam("dados") int dados,
                                @RequestParam("faces") int faces,
                                Model model){
        model.addAttribute("resultados", S_Dados.jogarDados(dados, faces));
        return "pv_resultado";
    }
}
