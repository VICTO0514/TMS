package util;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBConnection {

    private static Connection connection;

    private DBConnection() {}

    public static Connection getConnection() {

        if (connection != null) return connection;

        try {
            Properties props = new Properties();
            try (var input = DBConnection.class.getClassLoader().getResourceAsStream("db.properties")) {
                if (input == null) {
                    throw new RuntimeException("db.properties not found in classpath");
                }
                props.load(input);
            }

            String url  = props.getProperty("db.url");
            String user = props.getProperty("db.user");
            String pass = props.getProperty("db.password");

            connection = DriverManager.getConnection(url, user, pass);

            return connection;

        } catch (IOException | SQLException e) {
            throw new RuntimeException("Cannot connect to DB: " + e.getMessage(), e);
        }
    }
}
