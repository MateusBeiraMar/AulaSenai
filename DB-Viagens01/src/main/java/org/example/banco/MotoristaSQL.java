package org.example.banco;

import org.example.entidades.Motorista;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MotoristaSQL {
    public static List<Motorista> listaTodos() throws SQLException {
        Connection connection = ConnectionFactory.getConnection();
        PreparedStatement pstmt = connection.prepareStatement("Select * From Motoristas Order by ID");
        ArrayList<Motorista> ListaMotorista = new ArrayList<>();
        ResultSet rs = pstmt.executeQuery();
        while(rs.next()){
            Motorista motorista = new Motorista();
            motorista.setId(rs.getInt("id"));
            motorista.setNome(rs.getString("nome"));
            motorista.setIdade(rs.getInt("idade"));
            motorista.setSexo(rs.getString("sexo"));
            motorista.setId_cidade(rs.getInt("id_cidade"));
            ListaMotorista.add(motorista);
        }
        return ListaMotorista;
    }
}
