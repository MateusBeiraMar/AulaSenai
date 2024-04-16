package org.example.telas;

import org.example.banco.CidadeSQL;
import org.example.entidades.Cidade;

import java.util.List;

public class TelaCidade {

    public static void listaCity(){
        try {
            System.out.println("ID      CIDADE               UF");
            for (Cidade cidades : CidadeSQL.listeTodas()){
                System.out.printf("%-7d %-20s %-2s\n",cidades.getId(),cidades.getCidade(),cidades.getUf());
            }
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
