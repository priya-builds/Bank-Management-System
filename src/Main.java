import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BankOperations bank = new BankOperations();

        while (true) {

            System.out.println("\n===== BANK MANAGEMENT SYSTEM =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. View Account");
            System.out.println("5. Delete Account");
            System.out.println("6. Exit");
            System.out.print("Choose Option: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Initial Balance: ");
                    double balance = sc.nextDouble();
                    bank.createAccount(name, balance);
                    break;

                case 2:
                    System.out.print("Enter Account Number: ");
                    int depAcc = sc.nextInt();
                    System.out.print("Enter Amount: ");
                    double depAmt = sc.nextDouble();
                    bank.deposit(depAcc, depAmt);
                    break;

                case 3:
                    System.out.print("Enter Account Number: ");
                    int witAcc = sc.nextInt();
                    System.out.print("Enter Amount: ");
                    double witAmt = sc.nextDouble();
                    bank.withdraw(witAcc, witAmt);
                    break;

                case 4:
                    System.out.print("Enter Account Number: ");
                    int viewAcc = sc.nextInt();
                    bank.viewAccount(viewAcc);
                    break;

                case 5:
                    System.out.print("Enter Account Number: ");
                    int delAcc = sc.nextInt();
                    bank.deleteAccount(delAcc);
                    break;

                case 6:
                    System.out.println("Thank You for Using Bank System 💙");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice ❌");
            }
        }
    }
}
