package org.example.telas;

import org.example.banco.MotoristaSQL;
import org.example.entidades.Motorista;

public class TelaMotorista {
    public static void listaMotorista(){
        try {
            System.out.println("ID      NOME                 IDADE     SEXO     ID CIDADE");
            for (Motorista motorista : MotoristaSQL.listaTodos()){
                System.out.printf("%-7d %-20s %-9d %-2s %8d\n",motorista.getId(),motorista.getNome(),
                        motorista.getIdade(),motorista.getSexo(),motorista.getId_cidade());


            }
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
