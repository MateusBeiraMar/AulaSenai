package com.example.angel.service;

import com.example.angel.model.M_Usuario;
import com.example.angel.repository.R_Usuario;
import org.springframework.stereotype.Service;

@Service
public class S_Cadastro {
    private static R_Usuario rUsuario;

    public S_Cadastro(R_Usuario rUsuario) {
        this.rUsuario = rUsuario;
    }

    public static M_Usuario cadastrarUsuario(String usuario, String senha, String confSenha){

        if (!usuario.trim().equals("") && usuario != null && senha != null && senha.equals(confSenha)){
            M_Usuario mUsuario = new M_Usuario();
            mUsuario.setNomeUsuario(usuario);
            mUsuario.setSenha(senha);

            return rUsuario.save(mUsuario);
        }

        return null;

    }
}
