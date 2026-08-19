import java.util.Scanner;

public class BankApplication {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        // Receive account information
        String bankName = scan.nextLine();

        int userId = scan.nextInt();
        scan.nextLine();

        String userName = scan.nextLine();

        long accountNumber = scan.nextLong();
        scan.nextLine();

        String accountType = scan.nextLine();

<<<<<<< Updated upstream
        System.out.print("Enter Opening Balance: ");
        double openingBalance = scanner.nextDouble();
=======
        double openingBalance = scan.nextDouble();
>>>>>>> Stashed changes

        Bank bank = new Bank(bankName, userId, userName,
                accountNumber, accountType, openingBalance);

        bank.displayBankDetails();
        bank.displayUserDetails();
        bank.displayAccountDetails();

        String accountSummary = bank.accountSummary();
        System.out.println(accountSummary);

<<<<<<< Updated upstream
        scanner.nextLine();
        System.out.print("Enter Required Minimum Balance: ");
        double minimumBalance = scanner.nextDouble();
=======
        double minBalance = scan.nextDouble();
>>>>>>> Stashed changes

        boolean isMinBalanceMaintained = bank.hasMinimumBalance(minBalance);

        if (isMinBalanceMaintained) {
            System.out.println("Minimum balance is maintained.");
        } else {
            System.out.println("Minimum balance is not maintained.");
        }

<<<<<<< Updated upstream
        scanner.close();
=======
        scan.close();
>>>>>>> Stashed changes
    }
}