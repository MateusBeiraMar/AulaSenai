package com.reserva.notebook.controller;

import com.reserva.notebook.model.M_Usuario;
import com.reserva.notebook.service.S_Login;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import static java.lang.System.*;

@Controller
public class C_Login {

    @GetMapping("/")
    public String getLogin(){
        return "index";
    }
    @PostMapping("/")
    public String postLogin(@RequestParam("matricula") String matricula,
                            @RequestParam("senha") String senha,
                            HttpSession session,
                            Model model){

        M_Usuario usuario = S_Login.validaLogin(matricula, senha);
        session.setAttribute("usuario", usuario);
        if (session.getAttribute("usuario") != null){
            model.addAttribute("nome", usuario.getNome());
            return "home/home";
        }
        else{
            model.addAttribute("erro","Login e Senha inválidos");
            model.addAttribute("matricula",matricula);
            model.addAttribute("senha",senha);
            return "index";
        }
    }
}
