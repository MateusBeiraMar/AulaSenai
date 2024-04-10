package org.example.banco;

import org.example.entidades.Carro;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CarroSQL {

    public static Carro getCarroid(int id) throws SQLException {
        Connection connection = ConnectionFactory.getConnection();
        PreparedStatement ps = connection.prepareStatement(String.format("Select * From Carros Where id = %d",id));
        ResultSet rs = ps.executeQuery();

        if(rs.next()){
            Carro carro = new Carro();
            carro.setId(rs.getInt("id"));
            carro.setModelo(rs.getString("modelo"));
            carro.setPlaca(rs.getString("placa"));

            return carro;
        }else{
            return null;
        }
    }

    public static void salvarCarro(Carro carro) throws SQLException {
        Connection connection = ConnectionFactory.getConnection();

        if (carro.getId() != null){
            PreparedStatement pre = connection.prepareStatement("update Carros set modelo = ?, placa = ? where id = ?");
            pre.setString(1, carro.getModelo());
            pre.setString(2, carro.getPlaca());
            pre.setInt(3, carro.getId());
            pre.execute();
        }else{
            PreparedStatement pre = connection.prepareStatement("insert into Carros (modelo, placa) values (?, ?)");
            pre.setString(1, carro.getModelo());
            pre.setString(2, carro.getPlaca());
            pre.execute();
        }
    }

}
