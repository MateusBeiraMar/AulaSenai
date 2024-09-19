package com.primeiroAppSpring.HelloSpring.controle;

import com.primeiroAppSpring.HelloSpring.model.M_Usuario;
import com.primeiroAppSpring.HelloSpring.service.S_Cadastro;
import com.primeiroAppSpring.HelloSpring.service.S_Login;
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
    public String postCadastro(@RequestParam("Name") String name,
                                @RequestParam("Username") String userName,
                                @RequestParam("Password") String passWord,
                                @RequestParam("ConfirmPassword") String ConfirmPassWord){

        if (S_Cadastro.cadastrarUsuario(name, userName, passWord, ConfirmPassWord) != null){
            return "index";
        }

        return "redirect:/cadastro";
    }

}
