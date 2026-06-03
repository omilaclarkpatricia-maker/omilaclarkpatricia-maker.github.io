package DBConnection;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/payrolls_systems?useSSL=false&serverTimezone=UTC",
                "root",
                ""
            );

            return con;

        } catch (Exception e) {
            System.out.println(e);
            return null;
        }
    }
}