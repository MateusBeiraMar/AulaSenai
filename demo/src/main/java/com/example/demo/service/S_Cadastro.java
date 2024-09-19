package com.example.demo.service;

import com.example.demo.model.M_Usuario;

import com.example.demo.repository.R_Usuario;
import org.springframework.stereotype.Service;

@Service
public class S_Cadastro {

    private static R_Usuario r_usuario;

    public static M_Usuario cadastrarUsuario(String usuario, String senha){
        boolean podeSalvar = true;

        if (usuario.trim().equals("") || usuario == null){
            podeSalvar = false;
        }

        if (senha.trim().equals("") || senha == null){
            podeSalvar = false;
        }

        if (podeSalvar){
            M_Usuario m_usuario = new M_Usuario();
            m_usuario.setUsername(usuario);
            m_usuario.setPassword(senha);

            return r_usuario.save(m_usuario);
        }
        return null;
    }

}
