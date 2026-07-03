import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class UserService {

    // ================= USER REGISTRATION =================

    public static void registerUser(Connection con, Scanner sc) {

        try {

            System.out.println("\n========== USER REGISTRATION ==========");

            System.out.print("Enter Name : ");
            String name = sc.nextLine();

            System.out.print("Enter Mobile : ");
            String mobile = sc.nextLine();

            // ================= MOBILE VALIDATION =================

            if (mobile.length() != 10) {

                System.out.println("Mobile number must be 10 digits!");
                return;
            }

            // ================= CHECK EXISTING USER =================

            String checkSql = "SELECT * FROM users WHERE mobile = ?";

            PreparedStatement checkPs = con.prepareStatement(checkSql);
            checkPs.setString(1, mobile);

            ResultSet checkRs = checkPs.executeQuery();

            if (checkRs.next()) {

                System.out.println("User already exists with this mobile number!");
                return;
            }

            System.out.print("Enter Password : ");
            String password = sc.nextLine();

            // ================= INSERT USER =================

            String sql = "INSERT INTO users (name, mobile, password, balance) VALUES (?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, name);
            ps.setString(2, mobile);
            ps.setString(3, password);
            ps.setDouble(4, 0.0);

            int result = ps.executeUpdate();

            if (result > 0) {

                System.out.println("\n================================");
                System.out.println("User Registered Successfully!");
                System.out.println("Welcome to PayFlow, " + name);
                System.out.println("================================");
            }

        } catch (Exception e) {

            System.out.println("Error : " + e.getMessage());
        }
    }

    // ================= USER LOGIN =================

    public static String loginUser(Connection con, Scanner sc) {

        try {

            System.out.println("\n=============== LOGIN ===============");

            System.out.print("Enter Mobile : ");
            String mobile = sc.nextLine();

            System.out.print("Enter Password : ");
            String password = sc.nextLine();

            String sql = "SELECT * FROM users WHERE mobile = ? AND password = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, mobile);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("\n================================");
                System.out.println("Login Successful!");
                System.out.println("Welcome, " + rs.getString("name"));
                System.out.println("================================");

                return mobile;

            } else {

                System.out.println("Invalid Mobile Number or Password!");
                return null;
            }

        } catch (Exception e) {

            System.out.println("Error : " + e.getMessage());
            return null;
        }
    }
}