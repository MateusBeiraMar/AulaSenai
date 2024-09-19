package com.primeiroAppSpring.HelloSpring.service;

import com.primeiroAppSpring.HelloSpring.model.M_Usuario;
import com.primeiroAppSpring.HelloSpring.repository.R_Usuario;
import org.springframework.stereotype.Service;

@Service
public class S_Login {
    private static R_Usuario r_usuario;

    public S_Login(R_Usuario r_usuario) {
        this.r_usuario = r_usuario;
    }

    public static M_Usuario validaLogin(String username, String password){
        return r_usuario.getusuarioByUsuarioESenha(username,password);
    }

}
