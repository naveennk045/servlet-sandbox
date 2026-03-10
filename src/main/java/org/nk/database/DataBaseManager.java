package org.nk.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DataBaseManager {

    private static Connection connection;

    private DataBaseManager() {
    }

    public static Connection getConnection() throws SQLException {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }

        if (connection == null || connection.isClosed()) {

            String url = "jdbc:mysql://localhost:3306/user_db";
            String user = "root";
            String password = "mysql*@07";

            connection = DriverManager.getConnection(url, user, password);
        }

        return connection;
    }
}