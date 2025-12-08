package academias.model.Dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {
    private static Connection conexao;

    private ConnectionFactory(){}

    public static Connection getConnection(){
        try {
            if(conexao==null){
                //jdbc:gdbd://ip do servidor do BD:porta/database
                String url = "jdbc:mysql://127.0.0.1:3306/academias";
                String user= "root";
                String password="957618Murilo@";
                conexao = DriverManager.getConnection(url, user, password);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return conexao;
    }

}