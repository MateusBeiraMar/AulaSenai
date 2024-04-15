package org.example.telas;

import org.example.banco.CarroSQL;
import org.example.entidades.Carro;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import static org.example.banco.CarroSQL.ListaTodos;

public class TelaCarro {

    public static void test(){
        try {
            Carro carro = CarroSQL.getCarroid(5);
            carro.setModelo("Fuscão Preto");
            carro.setPlaca("BGXC1019");
            CarroSQL.salvarCarro(carro);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void test2(){
        try {
            Carro carro = new Carro();
            carro.setModelo("fuca azule");
            carro.setPlaca("BBBXXXX");
            CarroSQL.salvarCarro(carro);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void listaCarros(){
        try {
            List<Carro> carros = ListaTodos();

            System.out.println("ID    Placa      Modelo");
            for (Carro carro : carros) {
                System.out.printf("%-5d %-8s %-20s\n",carro.getId(),carro.getPlaca(),carro.getModelo());
            }
        }catch (Exception e){
            e.printStackTrace();
        }
    }


    public static void ProcuraCarro(){
        Scanner teclas = new Scanner(System.in);
        int idCarro = 0;
        do {
            System.out.print("Digite o numero do carro a procurar (0=fim): ");
            idCarro = teclas.nextInt();

            CarroSQL carroSQL = new CarroSQL();
            Carro carro = null;
            try {
                carro = carroSQL.getCarroid(idCarro);
            } catch (SQLException e) {
                e.printStackTrace(); // pra saber que raios aconteceu
                System.out.println("Erro de banco de dados.");
            }
            System.out.println(carro);
        } while(idCarro != 0);
    }
}
