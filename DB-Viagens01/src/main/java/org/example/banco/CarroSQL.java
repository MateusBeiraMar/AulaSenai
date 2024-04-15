package org.example.banco;

import org.example.entidades.Carro;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CarroSQL {

    public static List<Carro> ListaTodos() throws SQLException {
        Connection connection = ConnectionFactory.getConnection();
        PreparedStatement pstmt = connection.prepareStatement("Select * From Carros Order by ID");
        ArrayList<Carro> ListaCarro = new ArrayList<>();
        ResultSet rs = pstmt.executeQuery();
        while(rs.next()){
            Carro carro = new Carro();
            carro.setId(rs.getInt("id"));
            carro.setModelo(rs.getString("modelo"));
            carro.setPlaca(rs.getString("placa"));
            ListaCarro.add(carro);
        }
        return ListaCarro;
    }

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

        PreparedStatement pre;
        if (carro.getId() != null){
            pre = connection.prepareStatement("update Carros set modelo = ?, placa = ? where id = ?");
            pre.setString(1, carro.getModelo());
            pre.setString(2, carro.getPlaca());
            pre.setInt(3, carro.getId());
        }else{
            pre = connection.prepareStatement("insert into Carros (modelo, placa) values (?, ?)");
            pre.setString(1, carro.getModelo());
            pre.setString(2, carro.getPlaca());
        }
        pre.execute();
    }

}
