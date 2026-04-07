package utils;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    private static Connection connection;

    private DBConnection(){};

    public static Connection getConnection() throws Exception{
        if(connection == null || connection.isClosed()){
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/flash_sale",
                    "root",
                    "123456"
            );
        }
        return connection;
    }
}
