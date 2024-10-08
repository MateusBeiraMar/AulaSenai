package com.keep.keep2.controller;

import com.keep.keep2.model.M_Atividade;
import com.keep.keep2.model.M_Resposta;
import com.keep.keep2.service.S_Atividade;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class C_Atividade {
    @GetMapping("/")
    public String getHome(Model model){
        model.addAttribute("atividades", S_Atividade.getAtividades());
        return "index";
    }
    @PostMapping("/cadastrar")
    public String cadastrar(@RequestParam("atividade") String atividade,
                            @RequestParam("data") String data,
                            Model model){
        M_Atividade m_atividade = S_Atividade.cadastrarAtividade(atividade, data);
        model.addAttribute("atividade",m_atividade);
        if(m_atividade != null){
            return "pv/atividade";
        }
        return "pv/empty";
    }

    @PostMapping("/deletarAtividade")
    @ResponseBody
    public M_Resposta deletar(@RequestParam("id") Long id){
        if (S_Atividade.removerAtividade(id)){
            return new M_Resposta(true, "Deu Bom!");
        }
        return new M_Resposta(false, "Deu Ruim!");
    }

    @PostMapping("/atualizarAtividade")
    @ResponseBody
    public M_Resposta atualizar(@RequestParam("id") Long id,
                                @RequestParam("concluida") boolean concluida){
        if (S_Atividade.atualizarAtividade(id, concluida)){
            return new M_Resposta(true, "Deu Bom!");
        }
        return new M_Resposta(false, "Deu Ruim!");
    }
}
