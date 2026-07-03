import java.sql.Connection;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Connection con = DBConnection.getConnection();

        if (con == null) {
            System.out.println("Database Connection Failed!");
            return;
        }

        CreateTables.createTables(con);

        Scanner sc = new Scanner(System.in);

        System.out.println("\n==================================");
        System.out.println("      WELCOME TO PAYFLOW");
        System.out.println("==================================");

        while (true) {

            System.out.println("\n========== MAIN MENU ==========");
            System.out.println("1. Register User");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.println("================================");

            System.out.print("Enter choice: ");

            int choice;

            try {
                choice = Integer.parseInt(sc.nextLine());

            } catch (Exception e) {

                System.out.println("Invalid Input!");
                continue;
            }

            switch (choice) {

                case 1:
                    UserService.registerUser(con, sc);
                    break;

                case 2:

                    String loggedInUser = UserService.loginUser(con, sc);

                    if (loggedInUser != null) {

                        walletMenu(con, sc, loggedInUser);
                    }

                    break;

                case 3:

                    System.out.println("\nThank You for Using PayFlow!");
                    System.out.println("Application Closed Successfully.");
                    return;

                default:

                    System.out.println("Invalid Choice!");
            }
        }
    }

    // ================= WALLET MENU =================

    public static void walletMenu(Connection con, Scanner sc, String mobile) {

        while (true) {

            System.out.println("\n======= WALLET DASHBOARD =======");
            System.out.println("1. Check Balance");
            System.out.println("2. Add Money");
            System.out.println("3. Transfer Money");
            System.out.println("4. Transaction History");
            System.out.println("5. Logout");
            System.out.println("================================");

            System.out.print("Enter choice: ");

            int wChoice;

            try {

                wChoice = Integer.parseInt(sc.nextLine());

            } catch (Exception e) {

                System.out.println("Invalid Input!");
                continue;
            }

            switch (wChoice) {

                case 1:

                    WalletService.checkBalance(con, mobile);
                    break;

                case 2:

                    WalletService.addMoney(con, mobile, sc);
                    break;

                case 3:

                    WalletService.transferMoney(con, mobile, sc);
                    break;

                case 4:

                    WalletService.transactionHistory(con, mobile);
                    break;

                case 5:

                    System.out.println("\nLogged Out Successfully!");
                    return;

                default:

                    System.out.println("Invalid Choice!");
            }
        }
    }
}