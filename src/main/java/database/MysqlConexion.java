package database;

import java.sql.Connection;
import java.sql.DriverManager;

public class MysqlConexion {

    public static Connection getConexion() {
        Connection cn = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            String url = "jdbc:mysql://localhost:3307/bembos?useSSL=false&serverTimezone=UTC";
            cn = DriverManager.getConnection(url, "root", "");

        } catch (Exception e) {
            e.printStackTrace();
        }

        return cn;
    }
}