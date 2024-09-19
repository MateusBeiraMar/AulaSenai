package com.example.demo.controler;

import com.example.demo.service.S_Cadastro;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class C_Cadastro {
    @GetMapping("/cadastro")
    public String getCadastro(){
        return "cadastro/cadastro";
    }

    @PostMapping("/cadastro")
    public String postCadastro(@RequestParam("Username") String userName,
                               @RequestParam("Password") String passWord){

        if (S_Cadastro.cadastrarUsuario(userName, passWord) != null){
            return "redirect:/cadastro";
        }

        return "/";
    }



}
