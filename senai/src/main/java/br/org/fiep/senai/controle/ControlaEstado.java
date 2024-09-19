// controle.ControlaEstado

package br.org.fiep.senai.controle;

import br.org.fiep.senai.dados.RepoEstado;
import br.org.fiep.senai.modelo.Estado;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/estado")
public class ControlaEstado {

    private final RepoEstado repoEstado;

    public ControlaEstado(RepoEstado repoEstado) {
        this.repoEstado = repoEstado;
    }

    @GetMapping("")
    public String listaEstados(Model model){
        List<Estado> lista = repoEstado.findAll();
        model.addAttribute("listaEstados", lista);

        return "listaEstados";

    }
}