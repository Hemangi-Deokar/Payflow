import java.sql.Connection;
import java.sql.Statement;

public class CreateTables {

    public static void createTables(Connection con) {

        try {

            Statement stmt = con.createStatement();

            // ================= USERS TABLE =================

            String usersTable = "CREATE TABLE IF NOT EXISTS users (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "name TEXT NOT NULL, " +
                    "mobile TEXT UNIQUE NOT NULL, " +
                    "password TEXT NOT NULL, " +
                    "balance REAL DEFAULT 0" +
                    ")";

            // ================= TRANSACTIONS TABLE =================

            String transactionTable = "CREATE TABLE IF NOT EXISTS transactions (" +
                    "txn_id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "sender_mobile TEXT, " +
                    "receiver_mobile TEXT, " +
                    "amount REAL, " +
                    "txn_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP" +
                    ")";

            stmt.execute(usersTable);
            stmt.execute(transactionTable);

            System.out.println("Tables Ready Successfully!");

        } catch (Exception e) {

            System.out.println("Table Creation Error : " + e.getMessage());
        }
    }
}