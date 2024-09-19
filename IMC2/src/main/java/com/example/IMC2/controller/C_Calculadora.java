package com.example.IMC2.controller;

import com.example.IMC2.model.M_Imc;
import com.example.IMC2.service.S_Calculadora;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class C_Calculadora {
    @GetMapping("/")
    public String getHome(){
        return "index";
    }

    @PostMapping("/")
    @ResponseBody
    public M_Imc postHome(@RequestParam("altura") float altura,
                          @RequestParam("peso") float peso){
        return S_Calculadora.calculaIMC(altura, peso);
    }
}
