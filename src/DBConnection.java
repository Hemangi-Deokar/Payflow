import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    static final String URL = "jdbc:sqlite:payflow.db";

    public static Connection getConnection() {

        try {

            Class.forName("org.sqlite.JDBC");

            Connection con = DriverManager.getConnection(URL);

            System.out.println("Database Connected Successfully!");

            return con;

        } catch (Exception e) {

            System.out.println("Database Connection Error : " + e.getMessage());

            return null;
        }
    }
}