package com.reserva.notebook.controller;

import com.reserva.notebook.model.M_Resposta;
import com.reserva.notebook.model.M_Usuario;
import com.reserva.notebook.service.S_Cadastro;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class C_Cadastro {
    @GetMapping("/cadastro")
    public String getCadastro() {
        return "/cadastro/usuario";
    }

    @PostMapping("/cadastro")
    public String postCadastro(
            @RequestParam("matricula") String matricula,
            @RequestParam("nome") String nome,
            @RequestParam("cpf") String cpf,
            @RequestParam("email") String email,
            @RequestParam("nivelAcesso") String nivelAcesso,
            Model model) {

        M_Resposta m_resposta = S_Cadastro.cadastrarUsuario(matricula, nome, cpf, email, nivelAcesso);
        if (m_resposta.isSucesso()){
            return "home/home";
        }else{
            model.addAttribute("erro", m_resposta.getMensagem());
            return "cadastro/cadastro";
        }
    }
}
