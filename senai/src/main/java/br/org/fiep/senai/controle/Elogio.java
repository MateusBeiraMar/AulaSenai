package br.org.fiep.senai.controle;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class Elogio {
    @GetMapping("/elogio")
    public String somar(@RequestParam(name = "nome") String nome, @RequestParam(name = "adjetivo") String adjetivo, Model model){
        model.addAttribute("nome",nome);
        model.addAttribute("adjetivo",adjetivo);

        return "elogio";

    }
}
