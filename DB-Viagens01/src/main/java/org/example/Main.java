package org.example;

import org.example.banco.CarroSQL;
import org.example.banco.ConnectionFactory;
import org.example.entidades.Carro;
import org.example.telas.TelaCarro;

import java.sql.SQLException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try{
            ConnectionFactory.getConnection();
        }catch(RuntimeException e){
            System.out.println("Erro de conexão com o banco de dados");
            return;
        }

        TelaCarro.test2();

        ConnectionFactory.closeConnection();

    }
}