package br.com.centroweg.atividade_api_rest.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {

    private static final String url = "jdbc:mysql://127.0.0.1:3306/biblioteca2?user=root";
    private static final String user = "root";
    private static final String password = "mysqlPW";

    public static Connection connect()throws SQLException{

        return DriverManager.getConnection(url, user, password);
    }

    public static void main(String[] args) {
        try{
            Connection conn = connect();

            if(conn.isClosed()){
                System.out.println("ERRO");
            } else {
                System.out.println("OK");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

}
