import java.sql.*;
import java.util.Scanner;

public class BankOperations {

    public void createAccount(String name, double balance) {
        try (Connection con = DBConnectionTest.getConnection()) {

            String query = "INSERT INTO accounts (account_holder, balance) VALUES (?, ?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, name);
            ps.setDouble(2, balance);

            ps.executeUpdate();
            System.out.println("Account Created Successfully ✅");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deposit(int accNo, double amount) {
        try (Connection con = DBConnectionTest.getConnection()) {

            String query = "UPDATE accounts SET balance = balance + ? WHERE account_number = ?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setDouble(1, amount);
            ps.setInt(2, accNo);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Amount Deposited ✅");
            else
                System.out.println("Account Not Found ❌");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void withdraw(int accNo, double amount) {
        try (Connection con = DBConnectionTest.getConnection()) {

            String checkQuery = "SELECT balance FROM accounts WHERE account_number = ?";
            PreparedStatement checkStmt = con.prepareStatement(checkQuery);
            checkStmt.setInt(1, accNo);

            ResultSet rs = checkStmt.executeQuery();

            if (rs.next()) {
                double currentBalance = rs.getDouble("balance");

                if (currentBalance >= amount) {

                    String updateQuery = "UPDATE accounts SET balance = balance - ? WHERE account_number = ?";
                    PreparedStatement updateStmt = con.prepareStatement(updateQuery);

                    updateStmt.setDouble(1, amount);
                    updateStmt.setInt(2, accNo);
                    updateStmt.executeUpdate();

                    System.out.println("Withdrawal Successful ✅");

                } else {
                    System.out.println("Insufficient Balance ❌");
                }
            } else {
                System.out.println("Account Not Found ❌");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewAccount(int accNo) {
        try (Connection con = DBConnectionTest.getConnection()) {

            String query = "SELECT * FROM accounts WHERE account_number = ?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, accNo);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Account Number: " + rs.getInt("account_number"));
                System.out.println("Account Holder: " + rs.getString("account_holder"));
                System.out.println("Balance: " + rs.getDouble("balance"));
            } else {
                System.out.println("Account Not Found ❌");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteAccount(int accNo) {
        try (Connection con = DBConnectionTest.getConnection()) {

            String query = "DELETE FROM accounts WHERE account_number = ?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, accNo);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Account Deleted ✅");
            else
                System.out.println("Account Not Found ❌");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
