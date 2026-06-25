package data;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {
        Connection con = null;

        try {
            Class.forName("org.postgresql.Driver");

            con = DriverManager.getConnection(
                    "jdbc:postgresql://localhost:5432/tourplan_db",
                    "postgres",
                    "Varshika@12");

            System.out.println("Database Connected Successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }

        return con;
    }
}