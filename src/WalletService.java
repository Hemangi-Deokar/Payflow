import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class WalletService {

    // ================= CHECK BALANCE =================

    public static void checkBalance(Connection con, String mobile) {

        try {

            String sql = "SELECT balance FROM users WHERE mobile = ?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, mobile);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("\n================================");
                System.out.println("Current Balance : Rs. " + rs.getDouble("balance"));
                System.out.println("================================");

            } else {

                System.out.println("User not found!");
            }

        } catch (Exception e) {

            System.out.println("Error : " + e.getMessage());
        }
    }

    // ================= ADD MONEY =================

    public static void addMoney(Connection con, String mobile, Scanner sc) {

        try {

            System.out.print("Enter amount to add : ");
            double amount = Double.parseDouble(sc.nextLine());

            if (amount <= 0) {

                System.out.println("Invalid Amount!");
                return;
            }

            String sql = "UPDATE users SET balance = balance + ? WHERE mobile = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setDouble(1, amount);
            ps.setString(2, mobile);

            int result = ps.executeUpdate();

            if (result > 0) {

                System.out.println("\n================================");
                System.out.println("Money Added Successfully!");
                System.out.println("Amount Added : Rs. " + amount);
                System.out.println("================================");

            } else {

                System.out.println("User not found!");
            }

        } catch (Exception e) {

            System.out.println("Error : " + e.getMessage());
        }
    }

    // ================= MONEY TRANSFER =================

    public static void transferMoney(Connection con, String senderMobile, Scanner sc) {

        try {

            System.out.print("Enter Receiver Mobile : ");
            String receiverMobile = sc.nextLine();

            if (receiverMobile.equals(senderMobile)) {

                System.out.println("Cannot transfer money to same account!");
                return;
            }

            System.out.print("Enter Amount : ");
            double amount = Double.parseDouble(sc.nextLine());

            if (amount <= 0) {

                System.out.println("Invalid Amount!");
                return;
            }

            // ================= CHECK SENDER =================

            String sql1 = "SELECT balance FROM users WHERE mobile = ?";

            PreparedStatement ps1 = con.prepareStatement(sql1);
            ps1.setString(1, senderMobile);

            ResultSet rs1 = ps1.executeQuery();

            if (!rs1.next()) {

                System.out.println("Sender not found!");
                return;
            }

            double senderBalance = rs1.getDouble("balance");

            if (senderBalance < amount) {

                System.out.println("Insufficient Balance!");
                return;
            }

            // ================= CHECK RECEIVER =================

            String sql2 = "SELECT * FROM users WHERE mobile = ?";

            PreparedStatement ps2 = con.prepareStatement(sql2);
            ps2.setString(1, receiverMobile);

            ResultSet rs2 = ps2.executeQuery();

            if (!rs2.next()) {

                System.out.println("Receiver not found!");
                return;
            }

            // ================= DEDUCT FROM SENDER =================

            String sql3 = "UPDATE users SET balance = balance - ? WHERE mobile = ?";

            PreparedStatement ps3 = con.prepareStatement(sql3);

            ps3.setDouble(1, amount);
            ps3.setString(2, senderMobile);

            ps3.executeUpdate();

            // ================= ADD TO RECEIVER =================

            String sql4 = "UPDATE users SET balance = balance + ? WHERE mobile = ?";

            PreparedStatement ps4 = con.prepareStatement(sql4);

            ps4.setDouble(1, amount);
            ps4.setString(2, receiverMobile);

            ps4.executeUpdate();

            // ================= SAVE TRANSACTION =================

            String sql5 = "INSERT INTO transactions (sender_mobile, receiver_mobile, amount) VALUES (?, ?, ?)";

            PreparedStatement ps5 = con.prepareStatement(sql5);

            ps5.setString(1, senderMobile);
            ps5.setString(2, receiverMobile);
            ps5.setDouble(3, amount);

            ps5.executeUpdate();

            System.out.println("\n================================");
            System.out.println("Transaction Successful!");
            System.out.println("Transferred To : " + receiverMobile);
            System.out.println("Amount : Rs. " + amount);
            System.out.println("================================");

        } catch (Exception e) {

            System.out.println("Error : " + e.getMessage());
        }
    }

    // ================= TRANSACTION HISTORY =================

    public static void transactionHistory(Connection con, String mobile) {

        try {

            String sql = "SELECT * FROM transactions " +
                    "WHERE sender_mobile = ? OR receiver_mobile = ? " +
                    "ORDER BY txn_date DESC";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, mobile);
            ps.setString(2, mobile);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n========== TRANSACTION HISTORY ==========");

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("----------------------------------------");
                System.out.println("From   : " + rs.getString("sender_mobile"));
                System.out.println("To     : " + rs.getString("receiver_mobile"));
                System.out.println("Amount : Rs. " + rs.getDouble("amount"));
                System.out.println("Date   : " + rs.getTimestamp("txn_date"));
            }

            if (!found) {

                System.out.println("No Transactions Found!");
            }

            System.out.println("----------------------------------------");

        } catch (Exception e) {

            System.out.println("Error : " + e.getMessage());
        }
    }
}