package com.reserva.notebook.service;

import com.reserva.notebook.model.M_Resposta;
import com.reserva.notebook.model.M_Usuario;
import com.reserva.notebook.repository.R_Usuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class S_Cadastro {

    @Autowired
    private static R_Usuario r_usuario;
    public static M_Resposta cadastrarUsuario(String matricula,
                                              String nome,
                                              String cpf,
                                              String email,
                                              String nivel){
        boolean podeSalvar = true;
        String mensagem = "";

        if (matricula.trim().equals("") || matricula == null){
            podeSalvar = false;
            mensagem += "A matricula precisa ser preenchida</br>";
        }
        if (nome.trim().equals("") || nome == null){
            podeSalvar = false;
            mensagem += "O nome precisa ser preenchido</br>";
        }
        if (email.trim().equals("") || email == null){
            podeSalvar = false;
            mensagem += "O email precisa ser preenchido</br>";
        }
        if (nivel.trim().equals("") || nivel == null){
            podeSalvar = false;
            mensagem += "O nivel de acesso precisa ser informado!</br>";
        }
        if (podeSalvar){
            M_Usuario m_usuario = new M_Usuario();
            m_usuario.setMatricula(Long.parseLong(matricula));
            m_usuario.setNome(nome);
            m_usuario.setCpf(cpf);
            m_usuario.setEmail(email);
            m_usuario.setNivelAcesso(Integer.parseInt(nivel));
            m_usuario.setAtiva(true);
            m_usuario.setSenha(S_GeradorSenha.gerarSenha(4,4,1));
            r_usuario.save(m_usuario);
            return new M_Resposta(podeSalvar,mensagem);
        }
        return null;
    }

}
