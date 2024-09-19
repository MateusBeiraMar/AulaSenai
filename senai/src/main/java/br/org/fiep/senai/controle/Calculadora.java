package br.org.fiep.senai.controle;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class Calculadora {
    @GetMapping("/soma")
    public String somar(@RequestParam(name = "num1") Integer num1, @RequestParam(name = "num2") Integer num2, Model model){
        Integer soma = num1 + num2;
        model.addAttribute("num1",num1);
        model.addAttribute("num2",num2);
        model.addAttribute("soma",soma);

        return "calculadora";

    }
}
