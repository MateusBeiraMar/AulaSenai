import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {

        try {
            Connection connection = ConnectionFactory.getConnection();

            if (connection != null){
                try {
                    PreparedStatement ps = connection.prepareStatement("SELECT nome FROM motoristas ORDER BY nome");
                    ResultSet rs = ps.executeQuery();
                    while (rs.next()) {
                        System.out.println(rs.getString("nome"));
                    }
                } catch (SQLException e){
                    e.printStackTrace();
                } finally {
                    try {
                        connection.close();
                    } catch (SQLException e) {
                        e.printStackTrace();
                    }
                }
            }

        } catch (Exception e){
            System.out.println("Deu Ruim");
            e.printStackTrace();
        }



    }
}