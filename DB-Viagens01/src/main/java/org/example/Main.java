package org.example;
import org.example.banco.ConnectionFactory;
import org.example.telas.TelaCarro;

public class Main {
    public static void main(String[] args) {
        try{
            ConnectionFactory.getConnection();
        }catch(RuntimeException e){
            System.out.println("Erro de conexão com o banco de dados");
            return;
        }

        TelaCarro.listaCarros();

        ConnectionFactory.closeConnection();

    }
}