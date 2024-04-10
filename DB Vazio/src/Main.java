import dados.ConnectionFactory;
import entidades.Carros;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Connection connection = ConnectionFactory.getConnection();

        try{
            if (connection != null){
                try{
                    PreparedStatement pstmt = connection.prepareStatement("Select * From Carros");
                    ResultSet rs = pstmt.executeQuery();

                    List<Carros> Carro = new ArrayList<>();

                    while (rs.next()){
                        Carro.add(new Carros(rs.getInt("id"),
                                rs.getString("modelo"), rs.getString("placa")));
                    }

                    for (int i = 0; i < Carro.size(); i++){
                        System.out.println("ID: " + Carro.get(i).getId());
                        System.out.println("Modelo: " + Carro.get(i).getModelo());
                        System.out.println("Placa: " + Carro.get(i).getPlaca());
                        System.out.println();
                    }

                }catch(Exception e){
                    e.printStackTrace();
                }
            }
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            ConnectionFactory.closeConnection();
        }
    }
}
