package com.reserva.notebook.service;

import com.reserva.notebook.model.M_Usuario;
import com.reserva.notebook.repository.R_Usuario;
import org.springframework.stereotype.Service;

@Service
public class S_Login {
    private static R_Usuario r_usuario;

    public S_Login (R_Usuario r_usuario) {
        this.r_usuario = r_usuario;
    }

    public static M_Usuario validaLogin(String matricula, String senha){
        try {
            return r_usuario.verificaLogin(Long.parseLong(matricula), senha);
        }
        catch (Exception e){
            return null;
        }
    }
}
