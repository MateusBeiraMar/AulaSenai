package com.example.angel.controller;

import com.example.angel.service.S_Cadastro;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class C_Usuario {
    @GetMapping("/cadastro")
    public String getCadastro(){
        return "cadastro/cadastro";
    }

    @PostMapping("/cadastro")
    public String postCadastro(@RequestParam("usuario") String usuario,
                               @RequestParam("senha") String senha,
                               @RequestParam("confSenha") String confSenha){
        if (S_Cadastro.cadastrarUsuario(usuario, senha, confSenha) == null){
            return "redirect:/";
        }else{
            return "redirect:/cadastro";
        }


    }
}
