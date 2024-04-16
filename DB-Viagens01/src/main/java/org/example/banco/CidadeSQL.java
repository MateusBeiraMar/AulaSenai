package org.example.banco;
import org.example.entidades.Cidade;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CidadeSQL {
    public static List<Cidade> listeTodas() throws SQLException {
        Connection connection = ConnectionFactory.getConnection();
        PreparedStatement pstmt = connection.prepareStatement("Select * From Cidades Order by ID");
        ArrayList<Cidade> ListaCidade = new ArrayList<>();
        ResultSet rs = pstmt.executeQuery();
        while(rs.next()){
            Cidade cidade = new Cidade();
            cidade.setId(rs.getInt("id"));
            cidade.setCidade(rs.getString("cidade"));
            cidade.setUf(rs.getString("uf"));
            ListaCidade.add(cidade);
        }
        return ListaCidade;
    }
}
