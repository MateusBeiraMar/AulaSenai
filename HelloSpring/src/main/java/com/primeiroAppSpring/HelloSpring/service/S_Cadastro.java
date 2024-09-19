package com.primeiroAppSpring.HelloSpring.service;

import com.primeiroAppSpring.HelloSpring.model.M_Usuario;
import com.primeiroAppSpring.HelloSpring.repository.R_Usuario;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
public class S_Cadastro {
    private static R_Usuario r_usuario;

    public S_Cadastro(R_Usuario r_usuario) {
        this.r_usuario = r_usuario;
    }

    public static M_Usuario cadastrarUsuario(String nome,String usuario, String senha, String confirmSenha){
        boolean podeSalvar = true;

        if (usuario.trim().equals("") || usuario == null){
            podeSalvar = false;
        }

        if (senha.trim().equals("") || senha == null || !senha.equals(confirmSenha)){
            podeSalvar = false;
        }

        if (podeSalvar){
            M_Usuario m_usuario = new M_Usuario();
            m_usuario.setName(nome);
            m_usuario.setUsername(usuario);
            m_usuario.setPassword(senha);

            return r_usuario.save(m_usuario);
        }
        return null;
    }

}
